package com.np.koshvio.feature.products.domain.model

/** Clean domain model — independent of any network/DTO shape or framework. */
data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val imageUrl: String,
    val rating: Double,
    val ratingCount: Int,
)
