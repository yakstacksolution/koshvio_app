package com.np.koshvio.feature.products.data.remote.dto

import com.np.koshvio.feature.products.domain.model.Product
import kotlinx.serialization.Serializable

/** Wire model matching the remote JSON. Kept separate from the domain [Product]. */
@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: RatingDto = RatingDto(),
)

@Serializable
data class RatingDto(
    val rate: Double = 0.0,
    val count: Int = 0,
)

fun ProductDto.toProduct(): Product = Product(
    id = id,
    title = title,
    description = description,
    category = category,
    price = price,
    imageUrl = image,
    rating = rating.rate,
    ratingCount = rating.count,
)
