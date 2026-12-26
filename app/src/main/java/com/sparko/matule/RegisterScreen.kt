package com.sparko.matule

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.theme.AppTheme

private val EMAIL_REGEX = Regex("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$")

fun passwordProblem(password: String): String? = when {
    password.length < 8 -> "Минимум 8 символов"
    !password.any { it.isUpperCase() } -> "Нужна заглавная буква"
    !password.any { it.isLowerCase() } -> "Нужна строчная буква"
    !password.any { it.isDigit() } -> "Нужна цифра"
    !password.any { !it.isLetterOrDigit() } -> "Нужен спецсимвол"
    else -> null
}

@Composable
fun RegisterScreen(
    state: RegisterUiState,
    onSignUp: (String, String) -> Unit,
    onRegistered: () -> Unit,
    onErrorDismiss: () -> Unit,
    onBack: () -> Unit,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeat by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    LaunchedEffect(state) {
        if (state is RegisterUiState.Success) onRegistered()
    }

    val emailError = if (EMAIL_REGEX.matches(email.trim())) null else "Неверный формат почты"
    val passwordError = passwordProblem(password)
    val repeatError = if (repeat == password) null else "Пароли не совпадают"
    val formValid = emailError == null && passwordError == null && repeatError == null

    Column(modifier = Modifier.padding(16.dp)) {
        AppButton(text = "Назад", onClick = onBack)
        Spacer(modifier = Modifier.height(24.dp))
        BasicText(
            text = "Создание Профиля",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(36.dp))

        AppTextField(value = email, onValueChange = { email = it }, label = "Почта")
        if (submitted && emailError != null) ErrorText(emailError)
        Spacer(modifier = Modifier.height(24.dp))
        AppTextField(
            value = password,
            onValueChange = { password = it },
            label = "Пароль",
            isPassword = true,
            visible = false,
        )
        if (submitted && passwordError != null) ErrorText(passwordError)
        Spacer(modifier = Modifier.height(24.dp))
        AppTextField(
            value = repeat,
            onValueChange = { repeat = it },
            label = "Повторите пароль",
            isPassword = true,
            visible = false,
        )
        if (submitted && repeatError != null) ErrorText(repeatError)
        Spacer(modifier = Modifier.height(130.dp))

        AppButton(
            text = if (state is RegisterUiState.Loading) "Создаём..." else "Далее",
            onClick = {
                submitted = true
                if (formValid) onSignUp(email.trim(), password)
            },
            enabled = state !is RegisterUiState.Loading,
        )
        if (state is RegisterUiState.Error) {
            Spacer(modifier = Modifier.height(16.dp))
            BasicText(
                text = registerErrorMessage(state.type),
                modifier = Modifier.clickable(onClick = onErrorDismiss),
                style = AppTheme.typography.title3Medium.copy(color = Color.Red),
            )
        }
    }
}

@Composable
private fun ErrorText(text: String) {
    BasicText(
        text = text,
        style = AppTheme.typography.captionRegular.copy(color = Color.Red),
    )
}

internal fun registerErrorMessage(type: ErrorType): String = when (type) {
    ErrorType.EMAIL_ALREADY_EXISTS -> "Такая почта уже зарегистрирована"
    ErrorType.NETWORK -> "Нет соединения с интернетом"
    else -> "Не удалось создать аккаунт, попробуйте позже"
}