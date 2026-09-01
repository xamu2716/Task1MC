package com.example.task1mc.network
import com.example.task1mc.model.Product
import kotlinx.serialization.Serializable
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

val client = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}
suspend fun getProducts(): List<Product> {
    val productJson: ProductApi= client.get("https://dummyjson.com/products?limit=194").body()
    return productJson.products
}
@Serializable
data class ProductApi(
    val products: List<Product>
)