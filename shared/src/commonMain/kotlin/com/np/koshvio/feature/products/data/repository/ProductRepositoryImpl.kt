package com.np.koshvio.feature.products.data.repository

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import com.np.koshvio.core.domain.map
import com.np.koshvio.feature.products.data.remote.ProductRemoteDataSource
import com.np.koshvio.feature.products.data.remote.dto.toProduct
import com.np.koshvio.feature.products.domain.model.Product
import com.np.koshvio.feature.products.domain.repository.ProductRepository

/**
 * Concrete repository: orchestrates data sources (remote here; add a local cache later)
 * and maps DTOs to domain models. This is the only place that knows about both worlds.
 */
class ProductRepositoryImpl(
    private val remoteDataSource: ProductRemoteDataSource,
) : ProductRepository {

    private var cachedProducts: List<Product> = emptyList()

    override suspend fun getProducts(
        forceRefresh: Boolean,
    ): AppResult<List<Product>, DataError.Remote> {
        if (!forceRefresh && cachedProducts.isNotEmpty()) {
            return AppResult.Success(cachedProducts)
        }

        return remoteDataSource.getProducts().map { dtos ->
            dtos.map { it.toProduct() }.also { cachedProducts = it }
        }
    }

    override suspend fun getProduct(id: Int): AppResult<Product, DataError.Remote> {
        cachedProducts.firstOrNull { it.id == id }?.let {
            return AppResult.Success(it)
        }
        return remoteDataSource.getProduct(id).map { it.toProduct() }
    }
}
