package com.sparko.matule

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.AppSelect
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.theme.AppTheme

@Composable
fun ProfileScreen(
    onText: (
        firstName: String,
        middleName: String,
        lastName: String,
        birthDate: String,
        gender: String,
        email: String,
        password: String) -> Unit,
    onBack: () -> Unit,
) {
    var firstName by remember { mutableStateOf("") }
    var middleName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf<String?>(null) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeat by remember { mutableStateOf("") }

    val canContinue = firstName.isNotEmpty() && middleName.isNotEmpty() &&
            lastName.isNotEmpty() && birthDate.isNotEmpty() &&
            gender != null && email.isNotEmpty() &&
            password.isNotEmpty() && repeat == password

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        AppButton(text = "Назад", onClick = onBack)
        Spacer(modifier = Modifier.height(24.dp))

        BasicText(
            text = "Создание Профиля",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(24.dp))

        BasicText(
            text = "Без профиля вы не сможете создавать проекты.",
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.8f))
        )
        Spacer(modifier = Modifier.height(12.dp))

        BasicText(
            text = "В профиле будут храниться результаты проектов и ваши описания.",
            style = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark.copy(alpha = 0.8f))
        )
        Spacer(modifier = Modifier.height(36.dp))

        AppTextField(value = firstName, onValueChange = { firstName = it }, label = "Имя")
        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(value = middleName, onValueChange = { middleName = it }, label = "Отчество")
        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(value = lastName, onValueChange = { lastName = it }, label = "Фамилия")
        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(value = birthDate, onValueChange = { birthDate = it }, label = "Дата рождения")
        Spacer(modifier = Modifier.height(24.dp))

        AppSelect(
            label = "Пол",
            selected = gender,
            options = listOf("Мужчина", "Женщина"),
            onSelect = { gender = it },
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

        AppTextField(
            value = repeat,
            onValueChange = { repeat = it },
            label = "Повторите пароль",
            isPassword = true,
            visible = false,
        )
        Spacer(modifier = Modifier.height(24.dp))

        AppButton(text = "Далее", onClick = { onText(firstName, middleName, lastName, birthDate, gender.orEmpty(), email, password)
        }, enabled = canContinue)
    }
}