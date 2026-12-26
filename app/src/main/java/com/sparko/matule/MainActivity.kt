package com.sparko.matule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sparko.uikit.components.MainScaffold
import com.sparko.uikit.theme.AppTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.UserProfile
import com.sparko.uikit.components.AppMessageBanner
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

enum class AppScreen { SPLASH, LOGIN, PROFILE, CATALOG, PRODUCT_DETAIL, HOME, CART, PROJECT_CREATE, AUTH_CHOICE, REGISTER }
class MainActivity : ComponentActivity() {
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
                val projectViewModel: ProjectViewModel = viewModel(
                    factory = ProjectViewModelFactory(container.projectRepository)
                )

                val projectState by projectViewModel.state.collectAsStateWithLifecycle()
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
                        when (val result =
                            container.authRepository.getProfile(stored!!.accessToken)) {
                            is DataResult.Success -> viewModel.saveProfile(
                                result.data.firstName,
                                result.data.lastName,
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
                            success?.let {
                                viewModel.saveProfile(
                                    it.profile.firstName,
                                    it.profile.lastName,
                                    it.profile.email
                                )
                            }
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
                            },
                            onMyProjects = {
                                catalogViewModel.onCategorySelect("Мои")
                                viewModel.navigate(AppScreen.CATALOG)
                            },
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
                            Box(modifier = Modifier.fillMaxSize()) {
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
                                AppMessageBanner(
                                    message = (checkoutState as? CheckoutUiState.Error)?.let {
                                        checkoutErrorMessage(
                                            it.type
                                        )
                                    }
                                        ?: if (checkoutState is CheckoutUiState.Success) "Заказ успешно оформлен" else null,
                                    isError = checkoutState is CheckoutUiState.Error,
                                    onDismiss = { checkoutViewModel.dismissMessage() },
                                    modifier = Modifier.align(Alignment.TopCenter)
                                )
                            }
                        }
                    }

                    AppScreen.PROJECT_CREATE -> MainScaffold(
                        selectedIndex = 2,
                        onTabSelected = onTab
                    ) {
                        LaunchedEffect(projectState) {
                            val s = projectState
                            if (s is ProjectUiState.Success) {
                                viewModel.addProject(s.project)
                                projectViewModel.dismissError()
                                viewModel.navigate(AppScreen.HOME)
                            }
                        }
                        Box(modifier = Modifier.fillMaxSize()) {
                            ProjectCreateScreen(onConfirm = { project ->
                                projectViewModel.create(
                                    project
                                )
                            })
                            AppMessageBanner(
                                message = (projectState as? ProjectUiState.Error)?.let {
                                    checkoutErrorMessage(
                                        it.type
                                    )
                                },
                                isError = true,
                                onDismiss = { projectViewModel.dismissError() },
                                modifier = Modifier.align(Alignment.TopCenter),
                            )
                        }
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
                        Box(modifier = Modifier.fillMaxSize()) {
                            ProfileScreen(
                                onText = { first, middle, last, birth, gender, mail, pass ->
                                    registerViewModel.signUp(
                                        UserProfile(first, middle, last, birth, gender, mail),
                                        pass,
                                    )
                                },
                                onBack = { viewModel.navigate(AppScreen.AUTH_CHOICE) },
                            )
                            AppMessageBanner(
                                message = (registerState as? RegisterUiState.Error)?.let {
                                    registerErrorMessage(
                                        it.type
                                    )
                                },
                                isError = true,
                                onDismiss = { registerViewModel.dismissError() },
                                modifier = Modifier.align(Alignment.TopCenter)
                            )
                        }
                    }
                }
            }
        }
    }
}