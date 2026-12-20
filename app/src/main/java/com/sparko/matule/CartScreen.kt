package com.sparko.matule

import android.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import com.sparko.matule.domain.Product
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.totalPrice
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.QuantityStepper
import com.sparko.uikit.theme.AppTheme

@Composable
fun CartScreen(
    items: List<CartItem>,
    onIncrease: (Long) -> Unit,
    onDecrease: (Long) -> Unit,
    onRemove: (Long) -> Unit,
    onCheckout: () -> Unit,
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Spacer(modifier = Modifier.height(24.dp))
        BasicText(
            text = "Корзина",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(24.dp))
        items.forEach { item ->
            CartItemRow(
                item = item,
                onIncrease = { onIncrease(item.product.id) },
                onDecrease = { onDecrease(item.product.id) },
                onRemove = { onRemove(item.product.id) },
            )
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
                text = "${items.totalPrice()} ₽",
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        AppButton(text = "Перейти к оформлению заказа", onClick = {})
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit,
) {
    Column {
        BasicText(
            text = item.product.title,
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BasicText(
                text = "${item.product.price * item.quantity} ₽",
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
            QuantityStepper(
                quantity = item.quantity,
                onDecrease = onDecrease,
                onIncrease = onIncrease,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        BasicText(
            text = "Удалить",
            modifier = Modifier.clickable(onClick = onRemove),
            style = AppTheme.typography.title3Medium.copy(color = Color.Red.copy(alpha = 0.5f))
        )
    }
}