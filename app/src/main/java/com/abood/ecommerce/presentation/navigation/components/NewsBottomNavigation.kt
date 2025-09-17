package com.abood.ecommerce.presentation.navigation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.abood.ecommerce.R
import com.abood.ecommerce.ui.theme.ECommerceTheme
import kotlin.collections.forEachIndexed

@Composable
fun NewsBottomNavigation(
    items: List<BottomNavigationItem>,
    selected: Int,
    onItemClick: (Int) -> Unit,
) {
    NavigationBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp
    ) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = index == selected,
                onClick = { onItemClick(index) },
                icon = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(id = item.icon),
                            contentDescription = item.text,
                            modifier = Modifier.size(22.dp)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = item.text,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                },
                colors = NavigationBarItemDefaults.colors(

                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = MaterialTheme.colorScheme.surface
                ),
            )
        }
    }
}


data class BottomNavigationItem(
    @DrawableRes val icon: Int,
    val text: String,
)


@Preview(name = "Bottom Nav Light Mode", showBackground = true)
@Composable
fun NewsBottomNavigationPreviewLight() {
    ECommerceTheme(darkTheme = false) {
        val navController = rememberNavController()
        val items = listOf(
            BottomNavigationItem(icon = R.drawable.home, text = "Home"),
            BottomNavigationItem(icon = R.drawable.search, text = "Search"),
            BottomNavigationItem(icon = R.drawable.home, text = "Cart"),
            BottomNavigationItem(icon = R.drawable.search, text = "Favorite"),
            BottomNavigationItem(icon = R.drawable.home, text = "Profile")
        )
        NewsBottomNavigation(
            items = items,
            selected = 0,
            onItemClick = {}
        )
    }
}

@Preview(name = "Bottom Nav Dark Mode", showBackground = true)
@Composable
fun NewsBottomNavigationPreviewDark() {
    ECommerceTheme(darkTheme = true) {
        val navController = rememberNavController()
        val items = listOf(
            BottomNavigationItem(icon = R.drawable.home, text = "الرئيسية"),
            BottomNavigationItem(icon = R.drawable.search, text = "التصنيفات"),
            BottomNavigationItem(icon = R.drawable.home, text = "السلة"),
            BottomNavigationItem(icon = R.drawable.search, text = "المفضلة"),
            BottomNavigationItem(icon = R.drawable.home, text = "الحساب")
        )
        // هنا نستدعي دالة شريط التنقل
        NewsBottomNavigation(
            items = items,
            selected = 0, // بنخلي العنصر الأول هو المختار
            onItemClick = {}
        )
    }
}