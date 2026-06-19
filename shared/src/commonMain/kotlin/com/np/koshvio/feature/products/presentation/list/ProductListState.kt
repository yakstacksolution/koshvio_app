package com.np.koshvio.feature.products.presentation.list

import com.np.koshvio.feature.products.domain.model.Product

/** Immutable UI state for the product list screen (single source of truth for the view). */
data class ProductListState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val products: List<Product> = emptyList(),
    val errorMessage: String? = null,
)

/** User intents the screen can dispatch to its ViewModel (unidirectional data flow). */
sealed interface ProductListAction {
    data object OnRefresh : ProductListAction
    data object OnRetry : ProductListAction
}
