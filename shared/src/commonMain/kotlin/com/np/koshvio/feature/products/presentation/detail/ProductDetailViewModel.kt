package com.np.koshvio.feature.products.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.np.koshvio.core.domain.AppResult
import com.np.koshvio.core.presentation.toUiMessage
import com.np.koshvio.feature.products.domain.usecase.GetProductUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job

class ProductDetailViewModel(
    private val productId: Int,
    private val getProduct: GetProductUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailState())
    val state = _state.asStateFlow()
    private var loadJob: Job? = null

    init {
        load()
    }

    fun retry() = load()

    private fun load() {
        if (loadJob?.isActive == true) return
        loadJob = viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            when (val result = getProduct(productId)) {
                is AppResult.Success -> _state.update {
                    it.copy(isLoading = false, product = result.data)
                }
                is AppResult.Failure -> _state.update {
                    it.copy(isLoading = false, errorMessage = result.error.toUiMessage())
                }
            }
        }
    }
}
