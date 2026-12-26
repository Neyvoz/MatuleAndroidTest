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
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.totalPrice
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.QuantityStepper
import com.sparko.uikit.theme.AppTheme
import kotlinx.coroutines.delay

@Composable
fun CartScreen(
    items: List<CartItem>,
    onIncrease: (Long) -> Unit,
    onDecrease: (Long) -> Unit,
    onRemove: (Long) -> Unit,
    checkoutState: CheckoutUiState,
    onCheckout: () -> Unit,
    onMessageDismiss: () -> Unit,
    onOrderSuccess: () -> Unit,
) {
    LaunchedEffect(checkoutState) {
        when (checkoutState) {
            CheckoutUiState.Success -> {
                delay(5_000)
                onOrderSuccess()
            }

            is CheckoutUiState.Error -> {
                delay(5_000)
                onMessageDismiss()
            }

            else -> Unit
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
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
            AppButton(text = "Перейти к оформлению заказа", onClick = onCheckout)
            Spacer(modifier = Modifier.height(80.dp))
        }
        val message = when (checkoutState) {
            CheckoutUiState.Success -> "Заказ успешно оформлен"
            is CheckoutUiState.Error -> "Не удалось оформить заказ"
            else -> null
        }
        if (message != null) {
            BasicText(
                text = message,
                style = AppTheme.typography.title3Medium.copy(color = Color.White),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 24.dp)
                    .background(if (checkoutState is CheckoutUiState.Success) AppTheme.colors.primary else Color.Red)
                    .padding(16.dp)
            )
        }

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

internal fun checkoutErrorMessage(type: ErrorType): String {
    return when (type) {
        ErrorType.NETWORK -> "Нет соединения с интернетом"
        ErrorType.UNAUTHORIZED -> "Нет доступа к серверу"
        ErrorType.SERVER -> "Ошибка сервера"
        else -> "Не удалось оформить заказ"
    }
}