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
fun AuthChoiceScreen(
    onHaveAccount: () -> Unit,
    onNewAccount: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(48.dp))
        BasicText(
            text = "Добро пожаловать",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(text = "У меня есть аккаунт", onClick = onHaveAccount)
        Spacer(modifier = Modifier.height(12.dp))
        AppButton(text = "Создать аккаунт", onClick = onNewAccount)
    }
}