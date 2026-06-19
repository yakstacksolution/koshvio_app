package com.np.koshvio.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.np.koshvio.feature.splash.presentation.SplashScreen
import com.np.koshvio.feature.products.presentation.detail.ProductDetailScreen
import com.np.koshvio.feature.products.presentation.detail.ProductDetailViewModel
import com.np.koshvio.feature.products.presentation.list.ProductListScreen
import com.np.koshvio.feature.products.presentation.list.ProductListViewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Splash,
    ) {
        composable<Destination.Splash> {
            SplashScreen(
                onFinished = {
                    navController.navigate(Destination.ProductList) {
                        popUpTo<Destination.Splash> { inclusive = true }
                        launchSingleTop = true
                    }
                },
            )
        }

        composable<Destination.ProductList> {
            val viewModel = koinViewModel<ProductListViewModel>()
            val state by viewModel.state.collectAsStateWithLifecycle()
            ProductListScreen(
                state = state,
                onAction = viewModel::onAction,
                onProductClick = { productId ->
                    navController.navigate(Destination.ProductDetail(productId))
                },
            )
        }

        composable<Destination.ProductDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<Destination.ProductDetail>()
            val viewModel = koinViewModel<ProductDetailViewModel> {
                parametersOf(args.productId)
            }
            val state by viewModel.state.collectAsStateWithLifecycle()
            ProductDetailScreen(
                state = state,
                onBackClick = navController::navigateUp,
                onRetry = viewModel::retry,
            )
        }
    }
}
