package com.sparko.matule

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sparko.uikit.components.MainScaffold
import com.sparko.uikit.theme.AppTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle

enum class AppScreen { SPLASH, LOGIN, CREATE_PROFILE, PROFILE, CATALOG, PRODUCT_DETAIL, HOME, CART, PROJECT_CREATE}
class MainActivity : ComponentActivity() {
    private lateinit var container: AppContainer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        container = AppContainer(this)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                val viewModel: MainViewModel = viewModel()
                val catalogViewModel: CatalogViewModel = viewModel(
                    factory = CatalogViewModelFactory(container.productRepository, container.categoryStore)
                )
                val checkoutViewModel: CheckoutViewModel = viewModel(
                    factory = CheckoutViewModelFactory(container.orderRepository)
                )
                val checkoutState by checkoutViewModel.state.collectAsStateWithLifecycle()
                val current by viewModel.screen.collectAsStateWithLifecycle()
                val profile by viewModel.profile.collectAsStateWithLifecycle()
                val state by catalogViewModel.products.collectAsStateWithLifecycle()
                val query by catalogViewModel.query.collectAsStateWithLifecycle()
                val category by catalogViewModel.category.collectAsStateWithLifecycle()
                val selected by viewModel.selectedProduct.collectAsStateWithLifecycle()
                val cart by viewModel.cart.collectAsStateWithLifecycle()
                val projects by viewModel.project.collectAsStateWithLifecycle()

                val onTab: (Int) -> Unit = { index ->
                    when (index) {
                        0 -> viewModel.navigate(AppScreen.HOME)
                        1 -> viewModel.navigate(AppScreen.CATALOG)
                        2 -> viewModel.navigate(AppScreen.PROJECT_CREATE)
                        3 -> viewModel.navigate(AppScreen.PROFILE)
                    }
                }

                when (current) {
                    AppScreen.SPLASH -> SplashScreen(
                        onFinished = { viewModel.navigate(AppScreen.LOGIN)}
                    )

                    AppScreen.LOGIN -> LoginScreen(
                        onLoggedIn = { viewModel.navigate(AppScreen.CREATE_PROFILE)}
                    )

                    AppScreen.CREATE_PROFILE -> ProfileScreen(
                        onText = { first, last, mail ->
                            viewModel.saveProfile(first, last, mail)
                            viewModel.navigate(AppScreen.PROFILE)
                        }
                    )

                    AppScreen.PROFILE -> MainScaffold(
                        selectedIndex = 3,
                        onTabSelected = onTab
                    ) {
                        ProfileMainScreen(
                            firstName = profile.firstName,
                            lastName = profile.lastName,
                            email = profile.email,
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
                                onAddClick = {product ->
                                    viewModel.addToCart(product)
                                },
                                onProductClick = { product ->
                                    viewModel.selectProduct(product)
                                    viewModel.navigate(AppScreen.PRODUCT_DETAIL)
                                },
                                onCartClick = {viewModel.navigate(AppScreen.CART)}
                            )
                        }
                    }

                    AppScreen.PRODUCT_DETAIL -> selected?.let { product ->
                        ProductDetailScreen(
                            product = product,
                            onBack = { viewModel.navigate(AppScreen.CATALOG) },
                            onAddClick = {viewModel.addToCart(it)}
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
                            onAddClick = {product ->
                                viewModel.addToCart(product)
                            },
                            onProductClick = { product ->
                                viewModel.selectProduct(product)
                                viewModel.navigate(AppScreen.PRODUCT_DETAIL)
                            }
                        )
                    }

                    AppScreen.CART  -> {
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

                    AppScreen.PROJECT_CREATE  -> MainScaffold(
                        selectedIndex = 2,
                        onTabSelected = onTab
                    ) {
                        ProjectCreateScreen(onConfirm = {project ->
                            viewModel.addProject(project)
                            viewModel.navigate(AppScreen.HOME)
                        })
                    }
                }
            }
        }
    }
}