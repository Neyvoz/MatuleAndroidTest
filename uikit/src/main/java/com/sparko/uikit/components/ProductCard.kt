package com.sparko.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.uikit.theme.AppTheme

@Composable
fun ProductCard(
    title: String,
    category: String,
    price: String,
    onAddClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            BasicText(
                text = title,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
            Spacer(modifier = Modifier.height(4.dp))
            BasicText(
                text = category,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.5f))
            )
            Spacer(modifier = Modifier.height(4.dp))
            BasicText(
                text = price,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        AppButton(text = "Добавить", onClick = onAddClick, modifier = Modifier.width(120.dp))
    }
}