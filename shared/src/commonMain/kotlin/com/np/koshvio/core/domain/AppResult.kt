package com.np.koshvio.core.domain

/**
 * A typed, exhaustive result wrapper used across every layer instead of throwing exceptions.
 *
 * Domain and data layers return [AppResult] so callers are forced to handle the error case, and
 * errors are modelled as typed values ([AppError]) rather than stringly-typed messages.
 */
sealed interface AppResult<out D, out E : AppError> {
    data class Success<out D>(val data: D) : AppResult<D, Nothing>
    data class Failure<out E : AppError>(val error: E) : AppResult<Nothing, E>
}

/** Marker for every error type in the app. Feature/data errors implement this. */
interface AppError

/** Convenience alias for operations that succeed with no payload. */
typealias EmptyResult<E> = AppResult<Unit, E>

inline fun <T, E : AppError, R> AppResult<T, E>.map(transform: (T) -> R): AppResult<R, E> {
    return when (this) {
        is AppResult.Success -> AppResult.Success(transform(data))
        is AppResult.Failure -> this
    }
}

fun <T, E : AppError> AppResult<T, E>.asEmptyResult(): EmptyResult<E> = map {}

inline fun <T, E : AppError> AppResult<T, E>.onSuccess(action: (T) -> Unit): AppResult<T, E> {
    if (this is AppResult.Success) action(data)
    return this
}

inline fun <T, E : AppError> AppResult<T, E>.onFailure(action: (E) -> Unit): AppResult<T, E> {
    if (this is AppResult.Failure) action(error)
    return this
}

fun <T, E : AppError> AppResult<T, E>.getOrNull(): T? = (this as? AppResult.Success)?.data
