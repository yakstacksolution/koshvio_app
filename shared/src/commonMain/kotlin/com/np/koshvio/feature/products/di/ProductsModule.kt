package com.np.koshvio.feature.products.di

import com.np.koshvio.feature.products.data.remote.ProductRemoteDataSource
import com.np.koshvio.feature.products.data.repository.ProductRepositoryImpl
import com.np.koshvio.feature.products.domain.repository.ProductRepository
import com.np.koshvio.feature.products.domain.usecase.GetProductUseCase
import com.np.koshvio.feature.products.domain.usecase.GetProductsUseCase
import com.np.koshvio.feature.products.presentation.detail.ProductDetailViewModel
import com.np.koshvio.feature.products.presentation.list.ProductListViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/** All bindings for the products feature, kept local to the feature package. */
val productsModule = module {
    // data
    singleOf(::ProductRemoteDataSource)
    singleOf(::ProductRepositoryImpl) bind ProductRepository::class

    // domain
    factoryOf(::GetProductsUseCase)
    factoryOf(::GetProductUseCase)

    // presentation
    viewModelOf(::ProductListViewModel)
    viewModel { (productId: Int) -> ProductDetailViewModel(productId, get()) }
}
