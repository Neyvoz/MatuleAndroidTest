package com.sparko.matule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.sparko.uikit.components.MainScaffold
import com.sparko.uikit.theme.AppTheme

enum class AppScreen { SPLASH, LOGIN, CREATE_PROFILE, PROFILE, CATALOG, PRODUCT_DETAIL, HOME, CART, PROJECT_CREATE}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                var current by remember { mutableStateOf(AppScreen.SPLASH) }
                var savedFirstName by remember { mutableStateOf("") }
                var savedLastName by remember { mutableStateOf("") }
                var savedEmail by remember { mutableStateOf("") }

                when (current) {
                    AppScreen.SPLASH -> SplashScreen(
                        onFinished = { current = AppScreen.LOGIN }
                    )

                    AppScreen.LOGIN -> LoginScreen(
                        onLoggedIn = { current = AppScreen.CREATE_PROFILE }
                    )

                    AppScreen.CREATE_PROFILE -> ProfileScreen(
                        onText = { first, last, mail ->
                            savedFirstName = first
                            savedLastName = last
                            savedEmail = mail
                            current = AppScreen.PROFILE
                        }
                    )
                    AppScreen.PROFILE -> MainScaffold(
                        selectedIndex = 3,
                        onTabSelected = { index ->
                            when (index) {
                                0 -> current = AppScreen.HOME
                                1 -> current = AppScreen.CATALOG
                                2 -> current = AppScreen.PROJECT_CREATE
                                3 -> current = AppScreen.PROFILE
                            }
                        }
                    ) {
                        ProfileMainScreen(
                            firstName = savedFirstName,
                            lastName = savedLastName,
                            email = savedEmail,
                        )
                    }
                    AppScreen.CATALOG -> MainScaffold(
                        selectedIndex = 1,
                        onTabSelected = { index ->
                            when (index) {
                                0 -> current = AppScreen.HOME
                                1 -> current = AppScreen.CATALOG
                                2 -> current = AppScreen.PROJECT_CREATE
                                3 -> current = AppScreen.PROFILE
                            }
                        }
                    ) {
                        CatalogScreen(
                            onProductClick = {current = AppScreen.PRODUCT_DETAIL},
                            onCartClick = {current = AppScreen.CART},
                        )
                    }
                    AppScreen.PRODUCT_DETAIL -> ProductDetailScreen(
                        title = "Рубашка Воскресенье для машинного вязания",
                        description = "Мой выбор для этих шапок — кардные составы, которые разглаживаются деликатным пушком.",
                        price = "690 ₽",
                        onBack = { current = AppScreen.CATALOG },
                    )
                    AppScreen.HOME -> MainScaffold(
                        selectedIndex = 0,
                        onTabSelected = { index ->
                            when (index) {
                                0 -> current = AppScreen.HOME
                                1 -> current = AppScreen.CATALOG
                                2 -> current = AppScreen.PROJECT_CREATE
                                3 -> current = AppScreen.PROFILE
                            }
                        }
                    ) {
                        HomeScreen()
                    }
                    AppScreen.CART  -> MainScaffold(
                        selectedIndex = 0,
                        onTabSelected = { index ->
                            when (index) {
                                0 -> current = AppScreen.HOME
                                1 -> current = AppScreen.CATALOG
                                2 -> current = AppScreen.PROJECT_CREATE
                                3 -> current = AppScreen.PROFILE
                            }
                        }
                    ) {
                        CartScreen()
                    }
                    AppScreen.PROJECT_CREATE  -> MainScaffold(
                        selectedIndex = 2,
                        onTabSelected = { index ->
                            when (index) {
                                0 -> current = AppScreen.HOME
                                1 -> current = AppScreen.CATALOG
                                2 -> current = AppScreen.PROJECT_CREATE
                                3 -> current = AppScreen.PROFILE
                            }
                        }
                    ) {
                        ProjectCreateScreen()
                    }
                }
            }
        }
    }
}