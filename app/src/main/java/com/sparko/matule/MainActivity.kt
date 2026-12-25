package com.sparko.matule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sparko.uikit.components.MainScaffold
import com.sparko.uikit.theme.AppTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.UserProfile
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

enum class AppScreen { SPLASH, LOGIN, PROFILE, CATALOG, PRODUCT_DETAIL, HOME, CART, PROJECT_CREATE, AUTH_CHOICE, REGISTER }class MainActivity : ComponentActivity() {
    private lateinit var container: AppContainer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        container = AppContainer(this)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                val viewModel: MainViewModel = viewModel(
                    factory = MainViewModelFactory(container.cartStore)
                )
                val catalogViewModel: CatalogViewModel = viewModel(
                    factory = CatalogViewModelFactory(
                        container.productRepository,
                        container.categoryStore
                    )
                )
                val checkoutViewModel: CheckoutViewModel = viewModel(
                    factory = CheckoutViewModelFactory(container.orderRepository)
                )
                val authViewModel: AuthViewModel = viewModel(
                    factory = AuthViewModelFactory(container.authRepository, container.sessionStore)
                )
                val registerViewModel: RegisterViewModel = viewModel(
                    factory = RegisterViewModelFactory(container.authRepository)
                )

                val loginState by authViewModel.state.collectAsStateWithLifecycle()
                val checkoutState by checkoutViewModel.state.collectAsStateWithLifecycle()
                val current by viewModel.screen.collectAsStateWithLifecycle()
                val profile by viewModel.profile.collectAsStateWithLifecycle()
                val state by catalogViewModel.products.collectAsStateWithLifecycle()
                val query by catalogViewModel.query.collectAsStateWithLifecycle()
                val category by catalogViewModel.category.collectAsStateWithLifecycle()
                val selected by viewModel.selectedProduct.collectAsStateWithLifecycle()
                val cart by viewModel.cart.collectAsStateWithLifecycle()
                val projects by viewModel.project.collectAsStateWithLifecycle()
                val registerState by registerViewModel.state.collectAsStateWithLifecycle()

                val onTab: (Int) -> Unit = { index ->
                    when (index) {
                        0 -> viewModel.navigate(AppScreen.HOME)
                        1 -> viewModel.navigate(AppScreen.CATALOG)
                        2 -> viewModel.navigate(AppScreen.PROJECT_CREATE)
                        3 -> viewModel.navigate(AppScreen.PROFILE)
                    }
                }

                LaunchedEffect(Unit) {
                    val stored = container.sessionStore.session.first()
                    val valid = stored != null &&
                            stored.expiresAtEpochSeconds > System.currentTimeMillis() / 1000
                    if (valid) {
                        when (val result = container.authRepository.getProfile(stored!!.accessToken)) {
                            is DataResult.Success -> viewModel.saveProfile(
                                result.data.firstName,
                                result.data.middleName,
                                result.data.email,
                            )
                            is DataResult.Error -> if (result.type == ErrorType.UNAUTHORIZED) {
                                container.sessionStore.clear()
                            }
                        }
                    }
                    viewModel.navigate(if (valid) AppScreen.HOME else AppScreen.AUTH_CHOICE)
                }

                when (current) {
                    AppScreen.SPLASH -> SplashScreen(
                        onFinished = { viewModel.navigate(AppScreen.AUTH_CHOICE) }
                    )

                    AppScreen.LOGIN -> LoginScreen(
                        state = loginState,
                        onSignIn = { email, password -> authViewModel.signIn(email, password) },
                        onLoggedIn = {
                            val success = loginState as? LoginUiState.Success
                            success?.let { viewModel.saveProfile(it.profile.firstName, it.profile.lastName, it.profile.email) }
                            viewModel.navigate(AppScreen.HOME)
                        },
                        onErrorDismiss = { authViewModel.dismissError() },
                        onBack = { viewModel.navigate(AppScreen.AUTH_CHOICE) },
                    )

                    AppScreen.PROFILE -> MainScaffold(
                        selectedIndex = 3,
                        onTabSelected = onTab
                    ) {
                        ProfileMainScreen(
                            firstName = profile.firstName,
                            lastName = profile.lastName,
                            email = profile.email,
                            onSignOut = {
                                lifecycleScope.launch {
                                    container.sessionStore.clear()
                                    viewModel.navigate(AppScreen.AUTH_CHOICE)
                                }
                            }
                        )
                    }

                    AppScreen.CATALOG -> {
                        MainScaffold(
                            selectedIndex = 1,
                            onTabSelected = onTab
                        ) {
                            CatalogScreen(
                                items = cart,
                                state = state,
                                query = query,
                                projects = projects,
                                selectedCategory = category,
                                onQueryChange = catalogViewModel::onQueryChange,
                                onCategorySelect = catalogViewModel::onCategorySelect,
                                onAddClick = { product ->
                                    viewModel.addToCart(product)
                                },
                                onProductClick = { product ->
                                    viewModel.selectProduct(product)
                                    viewModel.navigate(AppScreen.PRODUCT_DETAIL)
                                },
                                onCartClick = { viewModel.navigate(AppScreen.CART) }
                            )
                        }
                    }

                    AppScreen.PRODUCT_DETAIL -> selected?.let { product ->
                        ProductDetailScreen(
                            product = product,
                            onBack = { viewModel.navigate(AppScreen.CATALOG) },
                            onAddClick = { viewModel.addToCart(it) }
                        )
                    }

                    AppScreen.HOME -> MainScaffold(
                        selectedIndex = 0,
                        onTabSelected = onTab
                    ) {
                        HomeScreen(
                            state = state,
                            query = query,
                            projects = projects,
                            selectedCategory = category,
                            onQueryChange = catalogViewModel::onQueryChange,
                            onCategorySelect = catalogViewModel::onCategorySelect,
                            onAddClick = { product ->
                                viewModel.addToCart(product)
                            },
                            onProductClick = { product ->
                                viewModel.selectProduct(product)
                                viewModel.navigate(AppScreen.PRODUCT_DETAIL)
                            }
                        )
                    }

                    AppScreen.CART -> {
                        DisposableEffect(Unit) {
                            onDispose { checkoutViewModel.dismissMessage() }
                        }
                        MainScaffold(
                            selectedIndex = 1,
                            onTabSelected = onTab
                        ) {
                            CartScreen(
                                items = cart,
                                onIncrease = { viewModel.changeQuantity(it, +1) },
                                onDecrease = { viewModel.changeQuantity(it, -1) },
                                onRemove = { viewModel.removeFromCart(it) },
                                onCheckout = { checkoutViewModel.checkout(cart) },
                                checkoutState = checkoutState,
                                onMessageDismiss = { checkoutViewModel.dismissMessage() },
                                onOrderSuccess = {
                                    viewModel.clearCart()
                                    checkoutViewModel.dismissMessage()
                                    viewModel.navigate(AppScreen.HOME)
                                }
                            )
                        }
                    }

                    AppScreen.PROJECT_CREATE -> MainScaffold(
                        selectedIndex = 2,
                        onTabSelected = onTab
                    ) {
                        ProjectCreateScreen(onConfirm = { project ->
                            viewModel.addProject(project)
                            viewModel.navigate(AppScreen.HOME)
                        })
                    }

                    AppScreen.AUTH_CHOICE -> AuthChoiceScreen(
                        onHaveAccount = { viewModel.navigate(AppScreen.LOGIN) },
                        onNewAccount = { viewModel.navigate(AppScreen.REGISTER) },
                    )

                    AppScreen.REGISTER -> {
                        LaunchedEffect(registerState) {
                            if (registerState is RegisterUiState.Success) {
                                viewModel.navigate(AppScreen.LOGIN)
                            }
                        }
                        ProfileScreen(
                            onText = { first, middle, last, birth, gender, mail, pass ->
                                registerViewModel.signUp(
                                    UserProfile(first, middle, last, birth, gender, mail),
                                    pass,
                                )
                            },
                            onBack = { viewModel.navigate(AppScreen.AUTH_CHOICE) },
                        )
                    }
                }
            }
        }
    }
}