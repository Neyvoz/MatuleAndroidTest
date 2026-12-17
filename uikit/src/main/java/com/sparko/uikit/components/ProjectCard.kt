package com.sparko.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
fun ProjectCard(
    name: String,
    type: String,
    dates: String,
    assignee: String,
    email: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            BasicText(
                text = name,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
            Spacer(modifier = Modifier.height(4.dp))
            BasicText(
                text = dates,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            BasicText(
                text = type,
                style = AppTheme.typography.title3Medium.copy(
                    color = AppTheme.colors.dark.copy(
                        alpha = 0.5f
                    )
                )
            )
            Column(horizontalAlignment = Alignment.End) {
                BasicText(
                    text = assignee,
                    style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
                )
                Spacer(modifier = Modifier.height(4.dp))
                BasicText(
                    text = email,
                    style = AppTheme.typography.title3Medium.copy(
                        color = AppTheme.colors.dark.copy(
                            alpha = 0.5f
                        )
                    )
                )
            }
        }
    }
}