package com.np.koshvio.core.network

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import kotlinx.coroutines.ensureActive
import kotlinx.serialization.SerializationException
import kotlin.coroutines.coroutineContext

/**
 * Executes a Ktor request and converts both transport exceptions and HTTP status codes
 * into a typed [AppResult]. Data sources call this instead of try/catching themselves.
 */
suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse,
): AppResult<T, DataError.Remote> {
    val response = try {
        execute()
    } catch (_: SocketTimeoutException) {
        return AppResult.Failure(DataError.Remote.REQUEST_TIMEOUT)
    } catch (e: Exception) {
        coroutineContext.ensureActive() // never swallow cancellation
        return AppResult.Failure(DataError.Remote.NO_INTERNET)
    }

    return response.toAppResult()
}

suspend inline fun <reified T> HttpResponse.toAppResult(): AppResult<T, DataError.Remote> {
    return when (status.value) {
        in 200..299 -> try {
            AppResult.Success(body<T>())
        } catch (_: NoTransformationFoundException) {
            AppResult.Failure(DataError.Remote.SERIALIZATION)
        } catch (_: SerializationException) {
            AppResult.Failure(DataError.Remote.SERIALIZATION)
        }
        408 -> AppResult.Failure(DataError.Remote.REQUEST_TIMEOUT)
        429 -> AppResult.Failure(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> AppResult.Failure(DataError.Remote.SERVER)
        else -> AppResult.Failure(DataError.Remote.UNKNOWN)
    }
}
