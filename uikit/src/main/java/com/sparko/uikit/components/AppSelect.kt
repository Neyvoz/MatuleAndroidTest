package com.sparko.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import com.sparko.uikit.theme.AppTheme

@Composable
fun AppSelect(
    label: String,
    selected: String?,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val borderColor = AppTheme.colors.stroke

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                .background(AppTheme.colors.primaryLight.copy(alpha = 0.3f))
                .clickable {expanded = !expanded}
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            BasicText(
                text = selected ?: label,
                style = AppTheme.typography.title3Medium.copy(
                    color = if (selected == null) AppTheme.colors.dark.copy(alpha = 0.5f) else AppTheme.colors.dark)
            )
        }
    }
    if (expanded) {
        options.forEach { options ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clickable{
                        onSelect(options)
                        expanded = false
                    }
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                BasicText(
                    text = options,
                    style = AppTheme.typography.title3Medium.copy(AppTheme.colors.dark)
                )
            }
        }
    }
}