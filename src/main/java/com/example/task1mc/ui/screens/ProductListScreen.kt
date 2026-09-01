package com.example.task1mc.ui.screens
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.task1mc.model.Product

// ---------------------------------------------------------
// COLORES
// ---------------------------------------------------------

private val Red = Color(0xFFFF4B4B)
private val Background = Color(0xFFF7F7F7)
private val LightRed = Color(0xFFFFEEEE)
private val Gray = Color(0xFF777777)

// ---------------------------------------------------------
// PANTALLA PRINCIPAL
// ---------------------------------------------------------

@Composable
fun ProductListScreen(
    products: List<Product>,
    onProductClick: (Product) -> Unit
) {

    var selectedFilter by remember {
        mutableStateOf("Newest")
    }

    Scaffold(
        containerColor = Background,

        bottomBar = {
            BottomNavigation()
        }

    ) { padding ->

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 0.dp,
                bottom = 20.dp
            ),

            horizontalArrangement = Arrangement.spacedBy(12.dp),

            verticalArrangement = Arrangement.spacedBy(14.dp)

        ) {


            item(
                span = {
                    GridItemSpan(2)
                }
            ) {

                HomeHeader()
            }


            item(
                span = {
                    GridItemSpan(2)
                }
            ) {

                SpecialOffer()
            }


            item(
                span = {
                    GridItemSpan(2)
                }
            ) {

                CategorySection()
            }


            item(
                span = {
                    GridItemSpan(2)
                }
            ) {

                Column {

                    Row(
                        modifier = Modifier.fillMaxWidth(),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Flash Sale",

                            fontSize = 20.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "02 : 12 : 56",

                            color = Red,

                            fontSize = 13.sp
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    LazyRow(

                        horizontalArrangement =
                            Arrangement.spacedBy(8.dp)

                    ) {

                        val filters = listOf(
                            "All",
                            "Newest",
                            "Popular",
                            "Clothes"
                        )

                        items(filters.size) { index ->

                            val filter = filters[index]

                            FilterButton(

                                text = filter,

                                selected =
                                    selectedFilter == filter,

                                onClick = {
                                    selectedFilter = filter
                                }
                            )
                        }
                    }
                }
            }


            items(products) { product ->

                ProductCard(

                    product = product,

                    onClick = {
                        onProductClick(product)
                    }
                )
            }
        }
    }
}


@Composable
fun HomeHeader() {

    Column(

        modifier = Modifier
            .fillMaxWidth()

            .clip(
                RoundedCornerShape(
                    bottomStart = 25.dp,
                    bottomEnd = 25.dp
                )
            )

            .background(Red)

            .padding(20.dp)
    ) {


        Row(

            modifier = Modifier.fillMaxWidth(),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Column {

                Text(

                    text = "Location",

                    color =
                        Color.White.copy(alpha = 0.7f),

                    fontSize = 12.sp
                )

                Row(

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    Icon(

                        imageVector =
                            Icons.Default.LocationOn,

                        contentDescription = null,

                        tint = Color.White,

                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(4.dp)
                    )

                    Text(

                        text = "New York, USA",

                        color = Color.White,

                        fontSize = 15.sp,

                        fontWeight =
                            FontWeight.Medium
                    )
                }
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Box(

                modifier = Modifier
                    .size(42.dp)

                    .background(
                        Color.White.copy(alpha = 0.2f),
                        CircleShape
                    ),

                contentAlignment =
                    Alignment.Center

            ) {

                Icon(

                    imageVector =
                        Icons.Default.Notifications,

                    contentDescription =
                        "Notifications",

                    tint = Color.White
                )
            }
        }

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(
                    Color.White,
                    RoundedCornerShape(12.dp)
                ),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Icon(

                imageVector =
                    Icons.Default.Search,

                contentDescription =
                    "Search",

                tint = Gray,

                modifier = Modifier.padding(
                    start = 14.dp
                )
            )

            Text(

                text = "Search",

                color = Gray,

                modifier = Modifier.padding(
                    start = 8.dp
                )
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = {}
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Tune,

                    contentDescription =
                        "Filters",

                    tint = Red
                )
            }
        }
    }
}


@Composable
fun SpecialOffer() {

    Column {

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Row(

            modifier = Modifier.fillMaxWidth(),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Text(

                text = "#SpecialForYou",

                fontSize = 18.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Text(

                text = "See All",

                color = Red,

                fontSize = 13.sp
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )


        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp)

                .clip(
                    RoundedCornerShape(18.dp)
                )

                .background(Red)

                .padding(20.dp)

        ) {

            Column {

                Text(

                    text = "Limited time!",

                    color = Color.White,

                    fontSize = 11.sp
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(

                    text = "Get Special Offer",

                    color = Color.White,

                    fontSize = 19.sp,

                    fontWeight =
                        FontWeight.Bold
                )

                Text(

                    text = "Up to 40% OFF",

                    color = Color.White,

                    fontSize = 18.sp
                )
            }

            Button(

                onClick = {},

                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .height(38.dp),

                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color.White
                    ),

                shape =
                    RoundedCornerShape(20.dp)

            ) {

                Text(

                    text = "Claim",

                    color = Red
                )
            }
        }
    }
}


@Composable
fun CategorySection() {

    Column {

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Row(

            modifier = Modifier.fillMaxWidth(),

            verticalAlignment =
                Alignment.CenterVertically

        ) {

            Text(

                text = "Category",

                fontSize = 18.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Text(

                text = "See All",

                color = Red,

                fontSize = 13.sp
            )
        }

        Spacer(
            modifier = Modifier.height(15.dp)
        )

        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.SpaceBetween

        ) {

            CategoryItem(
                icon = Icons.Default.Checkroom,
                name = "Clothes"
            )

            CategoryItem(
                icon = Icons.Default.Devices,
                name = "Electronics"
            )

            CategoryItem(
                icon = Icons.Default.ShoppingBag,
                name = "Shoes"
            )

            CategoryItem(
                icon = Icons.Default.Watch,
                name = "Watch"
            )
        }
    }
}


@Composable
fun CategoryItem(

    icon: ImageVector,

    name: String

) {

    Column(

        horizontalAlignment =
            Alignment.CenterHorizontally

    ) {

        Box(

            modifier = Modifier
                .size(55.dp)

                .background(
                    LightRed,
                    CircleShape
                ),

            contentAlignment =
                Alignment.Center

        ) {

            Icon(

                imageVector = icon,

                contentDescription = name,

                tint = Red,

                modifier = Modifier.size(26.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(

            text = name,

            fontSize = 11.sp
        )
    }
}


@Composable
fun FilterButton(

    text: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Box(

        modifier = Modifier

            .clip(
                RoundedCornerShape(20.dp)
            )

            .background(

                if (selected)
                    Red
                else
                    Color.White

            )

            .clickable {

                onClick()
            }

            .padding(

                horizontal = 17.dp,

                vertical = 9.dp
            )

    ) {

        Text(

            text = text,

            color =
                if (selected)
                    Color.White
                else
                    Color.Black,

            fontSize = 12.sp
        )
    }
}


@Composable
fun BottomNavigation() {

    NavigationBar(

        containerColor =
            Color.White

    ) {

        NavigationBarItem(

            selected = true,

            onClick = {},

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.Home,

                    contentDescription =
                        "Home"
                )
            },

            label = {

                Text(
                    text = "Home"
                )
            }
        )

        NavigationBarItem(

            selected = false,

            onClick = {},

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.FavoriteBorder,

                    contentDescription =
                        "Wishlist"
                )
            },

            label = {

                Text(
                    text = "Wishlist"
                )
            }
        )

        NavigationBarItem(

            selected = false,

            onClick = {},

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.ShoppingBag,

                    contentDescription =
                        "Cart"
                )
            },

            label = {

                Text(
                    text = "Cart"
                )
            }
        )

        NavigationBarItem(

            selected = false,

            onClick = {},

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.ChatBubbleOutline,

                    contentDescription =
                        "Chat"
                )
            },

            label = {

                Text(
                    text = "Chat"
                )
            }
        )

        NavigationBarItem(

            selected = false,

            onClick = {},

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.Person,

                    contentDescription =
                        "Profile"
                )
            },

            label = {

                Text(
                    text = "Profile"
                )
            }
        )
    }
}