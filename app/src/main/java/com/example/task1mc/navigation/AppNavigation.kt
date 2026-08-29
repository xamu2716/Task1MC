package com.example.task1mc.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.example.task1mc.model.ProductListViewModel
import com.example.task1mc.ui.screens.ProductDetailScreen
import com.example.task1mc.ui.screens.ProductListScreen
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

private val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(ProductList::class, ProductList.serializer())
            subclass(ProductDetail::class, ProductDetail.serializer())
        }
    }
}

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(navConfig, ProductList)
    val viewModel: ProductListViewModel = viewModel()
    val products by viewModel.products.collectAsState()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<ProductList> {
                ProductListScreen(
                    products = products,
                    onProductClick = { backStack.add(ProductDetail(it)) }
                )
            }
            entry<ProductDetail> { key ->
                ProductDetailScreen(product = key.item,)
            }
        }
    )
}