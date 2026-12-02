package com.sparko.matule

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.AppChip
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.components.ProductCard
import com.sparko.uikit.theme.AppTheme

@Composable
fun LoginScreen(onLoggedIn: () -> Unit) {
    var pin by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Spacer(modifier = Modifier.height(48.dp))
        BasicText(
            text = "Вход",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark)
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppTextField(
            value = pin,
            onValueChange = {if (it.length <= 4) pin = it},
            label = "Введите пароль",
            isPassword = true,
            visible = false,
        )
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(
            text = "Войти",
            onClick = onLoggedIn,
            enabled = pin.length == 4,
        )
    }
}