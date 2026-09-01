package com.example.task1mc.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.task1mc.model.Product

private val Red = Color(0xFFFF4B4B)
private val Gray = Color(0xFF777777)
private val Background = Color(0xFFF7F7F7)
private val StarColor = Color(0xFFFFB51B)

@Composable
fun ProductDetailScreen(
    product: Product
) {
    val context = LocalContext.current

    Scaffold(
        containerColor = Background
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(380.dp)
                    .background(Color(0xFFF1F1F1))
            ) {

                AsyncImage(
                    model = product.images.firstOrNull()
                        ?: product.thumbnail,
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = 60.dp,
                            bottom = 20.dp,
                            start = 20.dp,
                            end = 20.dp
                        ),
                    contentScale = ContentScale.Fit
                )

                IconButton(
                    onClick = {
                        val activity =
                            context as? ComponentActivity

                        activity
                            ?.onBackPressedDispatcher
                            ?.onBackPressed()
                    },
                    modifier = Modifier
                        .padding(
                            start = 12.dp,
                            top = 12.dp
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(20.dp)
            ) {

                Text(
                    text = product.title,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            val intent = Intent(
                                Intent.ACTION_DIAL,
                                Uri.parse("tel:${product.id}")
                            )

                            context.startActivity(intent)
                        }
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = product.category,
                        color = Gray,
                        fontSize = 14.sp
                    )

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = StarColor,
                        modifier = Modifier.size(17.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(4.dp)
                    )

                    Text(
                        text = product.rating.toString(),
                        color = Gray,
                        fontSize = 13.sp
                    )
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Text(
                    text = "Description",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = product.description,
                    color = Gray,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            val message =
                                "${product.title}: ${product.description}"

                            val intent = Intent(
                                Intent.ACTION_SEND
                            ).apply {
                                data = Uri.parse("smsto:")
                                putExtra(
                                    "sms_body",
                                    message
                                )
                            }

                            context.startActivity(intent)
                        }
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Tags",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(
                            rememberScrollState()
                        ),
                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    product.tags.forEach { tag ->

                        Box(
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(20.dp)
                                )
                                .background(
                                    Color(0xFFFFEEEE)
                                )
                                .padding(
                                    horizontal = 13.dp,
                                    vertical = 7.dp
                                )
                        ) {

                            Text(
                                text = tag,
                                color = Red,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Dimensions",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text =
                        "Width: ${product.dimensions.width}",
                    color = Gray,
                    fontSize = 14.sp
                )

                Text(
                    text =
                        "Height: ${product.dimensions.height}",
                    color = Gray,
                    fontSize = 14.sp
                )

                Text(
                    text =
                        "Depth: ${product.dimensions.depth}",
                    color = Gray,
                    fontSize = 14.sp
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Reviews",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                product.reviews.forEach { review ->

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = review.reviewerName,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(
                                modifier = Modifier.width(8.dp)
                            )

                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = StarColor,
                                modifier = Modifier.size(15.dp)
                            )

                            Spacer(
                                modifier = Modifier.width(3.dp)
                            )

                            Text(
                                text = review.rating.toString(),
                                fontSize = 12.sp,
                                color = Gray
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(3.dp)
                        )

                        Text(
                            text = review.reviewerEmail,
                            fontSize = 12.sp,
                            color = Gray
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            text = review.comment,
                            fontSize = 13.sp,
                            color = Gray
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Images",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(
                            rememberScrollState()
                        ),
                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    product.images.forEach { image ->

                        AsyncImage(
                            model = image,
                            contentDescription =
                                product.title,
                            modifier = Modifier
                                .size(110.dp)
                                .clip(
                                    RoundedCornerShape(12.dp)
                                ),
                            contentScale =
                                ContentScale.Crop
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )
            }
        }
    }
}