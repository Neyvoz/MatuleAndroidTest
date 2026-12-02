package com.sparko.matule

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.theme.AppTheme

@Composable
fun ProductDetailScreen(
    title: String,
    description: String,
    price: String,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        AppButton(text = "Назад", onClick = onBack)
        Spacer(modifier = Modifier.height(24.dp))
        BasicText(
            text = title,
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(16.dp))
        BasicText(
            text = description,
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.8f))
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(text = "Добавить за $price", onClick = {})
    }
}