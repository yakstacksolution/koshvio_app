package com.np.koshvio.feature.products

import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.domain.DataError
import com.np.koshvio.feature.products.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GetProductsUseCaseTest {

    @Test
    fun returns_products_sorted_by_rating_descending() = runTest {
        val repository = FakeProductRepository(
            products = listOf(
                product(id = 1, rating = 3.0),
                product(id = 2, rating = 4.8),
                product(id = 3, rating = 4.1),
            ),
        )
        val useCase = GetProductsUseCase(repository)

        val result = useCase()

        assertTrue(result is AppResult.Success)
        assertEquals(listOf(2, 3, 1), result.data.map { it.id })
    }

    @Test
    fun propagates_remote_error() = runTest {
        val useCase = GetProductsUseCase(
            FakeProductRepository(failWith = DataError.Remote.NO_INTERNET),
        )

        val result = useCase()

        assertTrue(result is AppResult.Failure)
        assertEquals(DataError.Remote.NO_INTERNET, result.error)
    }

    @Test
    fun forwards_force_refresh_to_repository() = runTest {
        var receivedForceRefresh = false
        val repository = object : com.np.koshvio.feature.products.domain.repository.ProductRepository {
            override suspend fun getProducts(forceRefresh: Boolean): AppResult<List<com.np.koshvio.feature.products.domain.model.Product>, DataError.Remote> {
                receivedForceRefresh = forceRefresh
                return AppResult.Success(emptyList())
            }

            override suspend fun getProduct(id: Int) =
                AppResult.Failure(DataError.Remote.UNKNOWN)
        }

        GetProductsUseCase(repository)(forceRefresh = true)

        assertTrue(receivedForceRefresh)
    }
}
