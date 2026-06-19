package com.np.koshvio.feature.products.domain.usecase

import com.np.koshvio.feature.products.domain.repository.ProductRepository

/** Loads a single product by id (used by the detail screen). */
class GetProductUseCase(
    private val repository: ProductRepository,
) {
    suspend operator fun invoke(id: Int) = repository.getProduct(id)
}
