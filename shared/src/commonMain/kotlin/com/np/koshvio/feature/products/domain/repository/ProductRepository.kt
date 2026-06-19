package com.np.koshvio.feature.products.domain.repository

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import com.np.koshvio.feature.products.domain.model.Product

/**
 * Repository abstraction owned by the domain layer. The data layer provides the
 * implementation, so domain/presentation never depend on Ktor, DTOs, or DB types.
 */
interface ProductRepository {
    suspend fun getProducts(forceRefresh: Boolean = false): AppResult<List<Product>, DataError.Remote>
    suspend fun getProduct(id: Int): AppResult<Product, DataError.Remote>
}
