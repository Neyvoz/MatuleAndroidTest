package com.sparko.matule

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.Project
import com.sparko.matule.domain.filterProducts
import com.sparko.uikit.components.AppChip
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.components.ProductCard
import com.sparko.uikit.theme.AppTheme

@Composable
fun HomeScreen(
    state: CatalogUiState,
    onProductClick: (Product) -> Unit,
    onAddClick: (Product) -> Unit,
    projects: List<Project>,
) {
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Все") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        AppTextField(value = search, onValueChange = { search = it }, label = "Искать описания")
        Spacer(modifier = Modifier.height(12.dp))
        BasicText(
            text = "Акции и новости",
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.6f))
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
            repeat(3) {
                Box(
                    modifier = Modifier
                        .size(width = 240.dp, height = 120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(AppTheme.colors.primary)
                        .padding(16.dp)
                ) {
                    BasicText(
                        text = "Акция",
                        style = AppTheme.typography.title1Semibold.copy(color = Color.White)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Row {
                listOf("Все", "Женщинам", "Мужчинам").forEach { item ->
                    AppChip(
                        text = item,
                        selected = category == item,
                        onClick = { category = item },
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        when (state) {
            is CatalogUiState.Loading -> BasicText(text = "Загрузка...")
            is CatalogUiState.Error -> BasicText(text = "Ошибка: ${state.type}")
            is CatalogUiState.Success -> filterProducts(state.products, search, category).forEach { product ->
                ProductCard(
                    title = product.title,
                    category = product.category,
                    price = "${product.price} ₽",
                    onAddClick = {onAddClick(product)},
                    onClick = { onProductClick(product) },
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}