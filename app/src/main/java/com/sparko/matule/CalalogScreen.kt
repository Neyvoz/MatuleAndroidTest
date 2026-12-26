package com.sparko.matule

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.Project
import com.sparko.matule.domain.totalPrice
import com.sparko.uikit.components.AppChip
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.components.ProductCard
import com.sparko.uikit.components.ProjectCard
import com.sparko.uikit.theme.AppTheme

@Composable
fun CatalogScreen(
    state: CatalogUiState,
    query: String,
    selectedCategory: String,
    onQueryChange: (String) -> Unit,
    onCategorySelect: (String) -> Unit,
    onProductClick: (Product) -> Unit,
    onCartClick: () -> Unit,
    onAddClick: (Product) -> Unit,
    items: List<CartItem>,
    projects: List<Project>
) {
    val categories = listOf("Все", "Женщинам", "Мужчинам", "Мои")

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            AppTextField(value = query, onValueChange = onQueryChange, label = "Искать описания")
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                categories.forEach { item ->
                    AppChip(
                        text = item,
                        selected = selectedCategory == item,
                        onClick = { onCategorySelect(item) },
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            if (selectedCategory == "Мои") {
                projects.forEach { project ->
                    ProjectCard(
                        name = project.name,
                        type = project.type,
                        dates = "${project.startDate} — ${project.endDate}",
                        assignee = project.assignee,
                        photoUri = project.photoUri,
                        email = project.email,
                        onClick = {},
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            } else {
                when (state) {
                    is CatalogUiState.Loading -> BasicText(text = "Загрузка...")
                    is CatalogUiState.Error -> BasicText(text = "Ошибка: ${state.type}")
                    is CatalogUiState.Success -> state.products.forEach { product ->
                        ProductCard(
                            title = product.title,
                            category = product.category,
                            price = "${product.price} ₽",
                            onAddClick = { onAddClick(product) },
                            onClick = { onProductClick(product) },
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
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
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BasicText(
                    text = "В корзину",
                    style = AppTheme.typography.title3Medium.copy(color = Color.White)
                )
                BasicText(
                    text = "${items.totalPrice()} ₽",
                    style = AppTheme.typography.title3Medium.copy(color = Color.White)
                )
            }
        }
    }
}