package com.np.koshvio.feature.products.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.presentation.toUiMessage
import com.np.koshvio.feature.products.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job

class ProductListViewModel(
    private val getProducts: GetProductsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProductListState())
    private var loadJob: Job? = null

    // Lazily loads on first collection and keeps the cache alive briefly across config changes.
    val state: StateFlow<ProductListState> = _state
        .onStart { if (_state.value.products.isEmpty()) loadProducts() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = _state.value,
        )

    fun onAction(action: ProductListAction) {
        when (action) {
            ProductListAction.OnRefresh -> loadProducts(isRefresh = true)
            ProductListAction.OnRetry -> loadProducts()
        }
    }

    private fun loadProducts(isRefresh: Boolean = false) {
        if (loadJob?.isActive == true) return
        loadJob = viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = !isRefresh,
                    isRefreshing = isRefresh,
                    errorMessage = null,
                )
            }

            when (val result = getProducts(forceRefresh = isRefresh)) {
                is AppResult.Success -> _state.update {
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        products = result.data,
                    )
                }

                is AppResult.Failure -> _state.update {
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        errorMessage = result.error.toUiMessage(),
                    )
                }
            }
        }
    }
}
