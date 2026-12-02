package com.sparko.matule

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppChip
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.components.ProductCard
import com.sparko.uikit.theme.AppTheme

@Composable
fun CatalogScreen(
    onProductClick: () -> Unit,
    onCartClick: () -> Unit
) {
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Все") }
    val categories = listOf("Все", "Женщинам", "Мужчинам")

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            AppTextField(value = search, onValueChange = { search = it }, label = "Искать описания")
            Spacer(modifier = Modifier.height(16.dp))
            Row {
                categories.forEach { item ->
                    AppChip(
                        text = item,
                        selected = category == item,
                        onClick = { category = item },
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            ProductCard(
                title = "Рубашка Воскресенье для машинного вязания",
                category = "Мужская одежда",
                price = "300 ₽",
                onAddClick = {},
                onClick = onProductClick,
            )
            Spacer(modifier = Modifier.height(12.dp))
            ProductCard(
                title = "Шорты вторник для машинного вязания",
                category = "Мужская одежда",
                price = "300 ₽",
                onAddClick = {},
                onClick = onProductClick,
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 80.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(AppTheme.colors.primary)
                .clickable(onClick = onCartClick)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,) {
                BasicText(
                    text = "В корзину",
                    style = AppTheme.typography.title3Medium.copy(color = Color.White)
                )
                BasicText(
                    text = "500 ₽",
                    style = AppTheme.typography.title3Medium.copy(color = Color.White)
                )
            }
        }
    }
}