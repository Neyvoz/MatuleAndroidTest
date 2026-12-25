package com.sparko.matule

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sparko.matule.domain.ErrorType
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.AppChip
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.components.ProductCard
import com.sparko.uikit.theme.AppTheme

@Composable
fun LoginScreen(
    state: LoginUiState,
    onSignIn: (String, String) -> Unit,
    onLoggedIn: () -> Unit,
    onErrorDismiss: () -> Unit,
    onBack: () -> Unit,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(state) {
        if (state is LoginUiState.Success) onLoggedIn()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(text = "Назад", onClick = onBack)
        Spacer(modifier = Modifier.height(24.dp))
        BasicText(
            text = "Вход",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppTextField(value = email, onValueChange = { email = it }, label = "Почта")
        Spacer(modifier = Modifier.height(24.dp))
        AppTextField(
            value = password,
            onValueChange = { password = it },
            label = "Пароль",
            isPassword = true,
            visible = false,
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(
            text = if (state is LoginUiState.Loading) "Вход..." else "Войти",
            onClick = { onSignIn(email.trim(), password) },
            enabled = email.isNotBlank() && password.isNotBlank() && state !is LoginUiState.Loading,
        )
        if (state is LoginUiState.Error) {
            Spacer(modifier = Modifier.height(16.dp))
            BasicText(
                text = loginErrorMessage(state.type),
                modifier = Modifier.clickable(onClick = onErrorDismiss),
                style = AppTheme.typography.title3Medium.copy(color = Color.Red),
            )
        }
    }
}

private fun loginErrorMessage(type: ErrorType): String = when (type) {
    ErrorType.INVALID_CREDENTIALS -> "Неверная почта или пароль"
    ErrorType.EMAIL_NOT_CONFIRMED -> "Почта не подтверждена"
    ErrorType.NETWORK -> "Нет соединения с интернетом"
    else -> "Не удалось войти, попробуйте позже"
}