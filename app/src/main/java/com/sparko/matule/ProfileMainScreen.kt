package com.sparko.matule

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppMenuRow
import com.sparko.uikit.components.AppToggle
import com.sparko.uikit.theme.AppTheme

@Composable
fun ProfileMainScreen(
    firstName: String,
    lastName: String,
    email: String,
    onSignOut: () -> Unit,
    onMyProjects: () -> Unit,
) {
    var notificationsOn by remember { mutableStateOf(true) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Spacer(modifier = Modifier.height(24.dp))
            BasicText(
                text = "$firstName $lastName",
                style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
            )
            Spacer(modifier = Modifier.height(4.dp))
            BasicText(
                text = email,
                style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.6f))
            )
            Spacer(modifier = Modifier.height(32.dp))

            AppMenuRow(text = "Мои заказы", onClick = onMyProjects)

            Row(
                modifier = Modifier.fillMaxWidth().height(56.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BasicText(
                    text = "Уведомления",
                    style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark)
                )
                AppToggle(
                    checked = notificationsOn,
                    onCheckedChange = { notificationsOn = it },
                )
            }
            Spacer(modifier = Modifier.height(200.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                BasicText(
                    text = "Политика конфиденциальности",
                    style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.5f))
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                BasicText(
                    text = "Пользовательское соглашение",
                    style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.5f))
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth() .clickable(onClick = onSignOut), contentAlignment = Alignment.Center) {
                BasicText(
                    text = "Выход",
                    style = AppTheme.typography.title3Medium.copy(color = Color.Red)
                )
            }
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
