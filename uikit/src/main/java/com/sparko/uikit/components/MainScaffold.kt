package com.sparko.uikit.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun MainScaffold(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    content: @Composable () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        content()
        AppNavBar(
            items = listOf(
                NavItem("Главная"),
                NavItem("Каталог"),
                NavItem("Проекты"),
                NavItem("Профиль"),
            ),
            selectedIndex = selectedIndex,
            onSelect = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
        )
    }
}