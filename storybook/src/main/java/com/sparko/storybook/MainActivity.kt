package com.sparko.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.AppSelect
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.components.AppToggle
import com.sparko.uikit.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                var firstName by remember { mutableStateOf("") }
                var middleName by remember { mutableStateOf("") }
                var lastName by remember { mutableStateOf("") }
                var birthDate by remember { mutableStateOf("") }
                var gender by remember { mutableStateOf<String?>(null) }
                var email by remember { mutableStateOf("") }
                val canContinue = firstName.isNotEmpty() && middleName.isNotEmpty() && lastName.isNotEmpty() && birthDate.isNotEmpty() && gender != null && email.isNotEmpty()
                Column(modifier = Modifier.padding(16.dp)) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Создание Профиля",
                        style = AppTheme.typography.title1ExtraBold.copy(AppTheme.colors.dark)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Без профиля вы не сможете создавать проекты.",
                        style = AppTheme.typography.captionRegular.copy(AppTheme.colors.dark.copy(alpha = 0.8f))
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "В профиле будут храниться результаты проектов и ваши описания.",
                        style = AppTheme.typography.captionRegular.copy(AppTheme.colors.dark.copy(alpha = 0.8f))
                    )
                    Spacer(modifier = Modifier.height(36.dp))
                    AppTextField(
                        value = firstName,
                        onValueChange = { firstName = it },
                        label = "Имя"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    AppTextField(
                        value = middleName,
                        onValueChange = { middleName = it },
                        label = "Отчество"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    AppTextField(
                        value = lastName,
                        onValueChange = { lastName = it },
                        label = "Фамилия"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    AppTextField(
                        value = birthDate,
                        onValueChange = { birthDate = it },
                        label = "Дата рождения"
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    AppSelect(
                        label = "Пол",
                        selected = gender,
                        options = listOf("Мужчина", "Женщина"),
                        onSelect = { gender = it }
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    AppTextField(value = email, onValueChange = { email = it }, label = "Почта")
                    Spacer(modifier = Modifier.height(200.dp))
                    AppButton(
                        text = "Далее",
                        onClick = {},
                        enabled = canContinue
                    )
                }
            }
        }
    }
}