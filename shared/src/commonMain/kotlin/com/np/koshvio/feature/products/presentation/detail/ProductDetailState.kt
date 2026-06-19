package com.np.koshvio.feature.products.presentation.detail

import com.np.koshvio.feature.products.domain.model.Product

data class ProductDetailState(
    val isLoading: Boolean = true,
    val product: Product? = null,
    val errorMessage: String? = null,
)
