package com.sparko.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sparko.uikit.theme.AppTheme

data class NavItem(val label: String)

@Composable
fun AppNavBar(
    items: List<NavItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items.forEachIndexed { index, item ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clickable{ onSelect(index)},
                contentAlignment = Alignment.Center
            ) {
                BasicText(
                    text = item.label,
                    style = AppTheme.typography.title3Medium.copy(
                        color = if (index == selectedIndex) AppTheme.colors.primary else AppTheme.colors.dark.copy(alpha = 0.5f)
                    )
                )
            }
        }
    }
}