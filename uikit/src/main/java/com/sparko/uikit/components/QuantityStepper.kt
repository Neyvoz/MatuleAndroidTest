package com.sparko.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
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
fun QuantityStepper(
    quantity: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background((AppTheme.colors.stroke))
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BasicText(
            text = "−",
            modifier = Modifier
                .clickable(onClick = onDecrease)
                .padding(horizontal = 12.dp, vertical = 6.dp),
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
        )
        BasicText(
            text = "$quantity",
            modifier = Modifier.padding(horizontal = 8.dp),
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
        )
        BasicText(
            text = "+",
            modifier = Modifier
                .clickable(onClick = onIncrease)
                .padding(horizontal = 12.dp, vertical = 6.dp),
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
        )
    }
}