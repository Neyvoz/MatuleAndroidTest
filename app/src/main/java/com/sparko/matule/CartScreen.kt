package com.sparko.matule

import androidx.compose.foundation.layout.Arrangement
import com.sparko.matule.domain.Product
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.theme.AppTheme

@Composable
fun CartScreen(items: List<Product>) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(24.dp))
        BasicText(
            text = "Корзина",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(24.dp))
        items.forEach { product ->
            CartItemRow(title = product.title, price = "${product.price} ₽")
            Spacer(modifier = Modifier.height(24.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BasicText(
                text = "Сумма",
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
            BasicText(
                text = "${items.sumOf { it.price }}₽",
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        AppButton(text = "Перейти к оформлению заказа", onClick = {})
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun CartItemRow(title: String, price: String) {
    Column {
        BasicText(
            text = title,
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BasicText(
                text = price,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
            BasicText(
                text = "1 штука",
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.5f))
            )
        }
    }
}