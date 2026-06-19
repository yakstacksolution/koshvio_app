package com.np.koshvio.feature.products.domain.usecase

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import com.np.koshvio.feature.products.domain.model.Product
import com.np.koshvio.feature.products.domain.repository.ProductRepository

/**
 * Encapsulates the "load all products" business action. Use cases keep ViewModels thin and
 * make business rules independently testable. Returns products sorted by rating (best first).
 */
class GetProductsUseCase(
    private val repository: ProductRepository,
) {
    suspend operator fun invoke(forceRefresh: Boolean = false): AppResult<List<Product>, DataError.Remote> {
        return when (val result = repository.getProducts(forceRefresh)) {
            is AppResult.Success -> AppResult.Success(
                result.data.sortedByDescending { it.rating },
            )
            is AppResult.Failure -> result
        }
    }
}
