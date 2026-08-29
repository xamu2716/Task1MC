package com.example.task1mc.navigation

import androidx.navigation3.runtime.NavKey
import com.example.task1mc.model.Product
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey

@Serializable
data object ProductList : Route

@Serializable
data class ProductDetail(val item: Product) : Route