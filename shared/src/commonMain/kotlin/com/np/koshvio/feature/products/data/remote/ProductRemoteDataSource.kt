package com.np.koshvio.feature.products.data.remote

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import com.np.koshvio.core.config.AppConfig
import com.np.koshvio.core.network.safeCall
import com.np.koshvio.feature.products.data.remote.dto.ProductDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get

/** Talks to the products HTTP API. Returns DTOs wrapped in a typed [AppResult]. */
class ProductRemoteDataSource(
    private val httpClient: HttpClient,
    private val config: AppConfig,
) {
    suspend fun getProducts(): AppResult<List<ProductDto>, DataError.Remote> =
        safeCall { httpClient.get("${config.apiBaseUrl}/products") }

    suspend fun getProduct(id: Int): AppResult<ProductDto, DataError.Remote> =
        safeCall { httpClient.get("${config.apiBaseUrl}/products/$id") }
}
