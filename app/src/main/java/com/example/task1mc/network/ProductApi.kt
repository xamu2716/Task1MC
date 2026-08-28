package com.example.task1mc.network
import com.example.task1mc.model.Product
import kotlinx.serialization.Serializable

@Serializable
data class ProductApi(
    val products: List<Product>
)