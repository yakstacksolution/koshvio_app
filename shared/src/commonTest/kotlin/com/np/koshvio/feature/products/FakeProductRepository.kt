package com.np.koshvio.feature.products

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import com.np.koshvio.feature.products.domain.model.Product
import com.np.koshvio.feature.products.domain.repository.ProductRepository

/** Test double — lets domain/presentation be tested with no network. */
class FakeProductRepository(
    private val products: List<Product> = emptyList(),
    private val failWith: DataError.Remote? = null,
) : ProductRepository {

    override suspend fun getProducts(forceRefresh: Boolean): AppResult<List<Product>, DataError.Remote> =
        failWith?.let { AppResult.Failure(it) } ?: AppResult.Success(products)

    override suspend fun getProduct(id: Int): AppResult<Product, DataError.Remote> {
        failWith?.let { return AppResult.Failure(it) }
        val product = products.firstOrNull { it.id == id }
        return product?.let { AppResult.Success(it) }
            ?: AppResult.Failure(DataError.Remote.UNKNOWN)
    }
}

fun product(id: Int, rating: Double): Product = Product(
    id = id,
    title = "Product $id",
    description = "desc",
    category = "cat",
    price = 9.99,
    imageUrl = "",
    rating = rating,
    ratingCount = 1,
)
