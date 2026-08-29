package com.example.task1mc.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.task1mc.model.Product
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.platform.LocalContext

@Composable
fun ProductDetailScreen(product: Product) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = product.title,
            modifier = Modifier.clickable {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:${product.id}")
                }
                context.startActivity(intent)
            }
        )
        Text(
            text = product.description,
            modifier = Modifier.clickable {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("smsto:")
                    putExtra("sms_body", "${product.title}: ${product.description}")
                }
                context.startActivity(intent)
            }
        )
        Text(text = product.category)
        Text(text = "Tags: ${product.tags.joinToString(", ")}")
        Text(text = "Dimensiones: ${product.dimensions.width}x${product.dimensions.height}x${product.dimensions.depth}")
        product.reviews.forEach { review ->
            Text(text = "Rating: ${review.rating} \n Comentario: ${review.comment} \n Fecha: ${review.date} \n Usuario: ${review.reviewerName} \n Email: ${review.reviewerEmail}")
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
        ) {
            product.images.forEach { url ->
                AsyncImage(
                    model = url,
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp)
                        .padding(4.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}