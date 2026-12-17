package com.example.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.ui.screens.AdminLoginDialog
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.DetailScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SearchScreen

object PicBdRoutes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val PROFILE = "profile"
    const val DETAIL = "detail/{photoId}"
    const val ADMIN = "admin"

    fun detailRoute(photoId: String): String = "detail/$photoId"
}

private enum class BottomNavTab(
    val route: String,
    @param:StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    HOME(
        route = PicBdRoutes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home"
    ),
    SEARCH(
        route = PicBdRoutes.SEARCH,
        labelRes = R.string.nav_search,
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_search"
    ),
    FAVORITES(
        route = PicBdRoutes.FAVORITES,
        labelRes = R.string.nav_favorites,
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_favorites"
    ),
    PROFILE(
        route = PicBdRoutes.PROFILE,
        labelRes = R.string.nav_profile,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        testTag = "nav_profile"
    )
}

@Composable
fun PicBdApp(
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isDetailScreen = currentDestination?.route?.startsWith("detail/") == true
    val isAdminScreen = currentDestination?.route == PicBdRoutes.ADMIN
    val isFullScreen = isDetailScreen || isAdminScreen

    val homePhotos by viewModel.homePhotos.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val homeSearchQuery by viewModel.homeSearchQuery.collectAsStateWithLifecycle()
    val exploreSearchQuery by viewModel.exploreSearchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val favoriteIds by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val favoritePhotos by viewModel.favoritePhotos.collectAsStateWithLifecycle()
    val downloadHistory by viewModel.downloadHistory.collectAsStateWithLifecycle()
    val uploadedPhotos by viewModel.uploadedPhotos.collectAsStateWithLifecycle()
    val allPhotos by viewModel.allPhotos.collectAsStateWithLifecycle()
    val userSettings by viewModel.userSettings.collectAsStateWithLifecycle()
    val detailActionState by viewModel.detailActionState.collectAsStateWithLifecycle()
    val isPublishing by viewModel.isPublishing.collectAsStateWithLifecycle()

    var profileTapCount by remember { mutableIntStateOf(0) }
    var lastProfileTapMs by remember { mutableLongStateOf(0L) }
    var showAdminLoginDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.messages.collect { msg ->
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun handleTabClick(tab: BottomNavTab) {
        if (tab == BottomNavTab.PROFILE) {
            val now = System.currentTimeMillis()
            profileTapCount = if (now - lastProfileTapMs <= 2500L) {
                profileTapCount + 1
            } else {
                1
            }
            lastProfileTapMs = now
            if (profileTapCount >= 5) {
                profileTapCount = 0
                showAdminLoginDialog = true
            }
        } else {
            profileTapCount = 0
        }
        navigateToTab(tab.route)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 840.dp && !isFullScreen

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavRail) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    BottomNavTab.entries.forEach { tab ->
                        val selected = currentDestination?.hierarchy?.any {
                            it.route == tab.route
                        } == true
                        NavigationRailItem(
                            selected = selected,
                            onClick = { handleTabClick(tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(tab.labelRes)
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(tab.labelRes),
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.testTag(tab.testTag)
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = if (isFullScreen) {
                    WindowInsets(0, 0, 0, 0)
                } else {
                    WindowInsets.statusBars
                },
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (!isFullScreen && !useNavRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 2.dp
                        ) {
                            BottomNavTab.entries.forEach { tab ->
                                val selected = currentDestination?.hierarchy?.any {
                                    it.route == tab.route
                                } == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { handleTabClick(tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) {
                                                tab.selectedIcon
                                            } else {
                                                tab.unselectedIcon
                                            },
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            fontWeight = if (selected) {
                                                FontWeight.Bold
                                            } else {
                                                FontWeight.Medium
                                            }
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = PicBdRoutes.HOME,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    composable(PicBdRoutes.HOME) {
                        HomeScreen(
                            photos = homePhotos,
                            selectedCategory = selectedCategory,
                            searchQuery = homeSearchQuery,
                            favoriteIds = favoriteIds,
                            onCategorySelected = viewModel::selectCategory,
                            onSearchQueryChange = viewModel::updateHomeSearch,
                            onPhotoClick = { photo ->
                                navController.navigate(PicBdRoutes.detailRoute(photo.id))
                            },
                            onFavoriteClick = viewModel::toggleFavorite,
                            modifier = Modifier.padding(top = 0.dp)
                        )
                    }

                    composable(PicBdRoutes.SEARCH) {
                        SearchScreen(
                            query = exploreSearchQuery,
                            results = searchResults,
                            recentSearches = userSettings.recentSearches,
                            favoriteIds = favoriteIds,
                            onQueryChange = viewModel::updateExploreSearch,
                            onSubmitSearch = viewModel::submitExploreSearch,
                            onClearHistory = viewModel::clearSearchHistory,
                            onPhotoClick = { photo ->
                                navController.navigate(PicBdRoutes.detailRoute(photo.id))
                            },
                            onFavoriteClick = viewModel::toggleFavorite
                        )
                    }

                    composable(PicBdRoutes.FAVORITES) {
                        FavoritesScreen(
                            favorites = favoritePhotos,
                            onPhotoClick = { photo ->
                                navController.navigate(PicBdRoutes.detailRoute(photo.id))
                            },
                            onRemoveFavorite = viewModel::toggleFavorite,
                            onExploreClick = { navigateToTab(PicBdRoutes.HOME) }
                        )
                    }

                    composable(PicBdRoutes.PROFILE) {
                        ProfileScreen(
                            settings = userSettings,
                            favoritesCount = favoritePhotos.size,
                            downloads = downloadHistory,
                            onUpdateDisplayName = viewModel::updateDisplayName,
                            onToggleHdDownloads = viewModel::setHdDownloads,
                            onClearFavorites = viewModel::clearAllFavorites,
                            onClearDownloads = viewModel::clearDownloadHistory,
                            onDownloadClick = { photoId ->
                                navController.navigate(PicBdRoutes.detailRoute(photoId))
                            }
                        )
                    }

                    composable(PicBdRoutes.ADMIN) {
                        AdminPanelScreen(
                            uploadedPhotos = uploadedPhotos,
                            isPublishing = isPublishing,
                            onBackClick = { navController.popBackStack() },
                            onPublishClick = viewModel::publishAdminPhoto,
                            onDeletePhoto = viewModel::deleteAdminPhoto,
                            onPhotoClick = { photo ->
                                navController.navigate(PicBdRoutes.detailRoute(photo.id))
                            },
                            onValidationError = viewModel::emitMessage
                        )
                    }

                    composable(
                        route = PicBdRoutes.DETAIL,
                        arguments = listOf(
                            navArgument("photoId") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val photoId = backStackEntry.arguments?.getString("photoId").orEmpty()
                        val photo = allPhotos.firstOrNull { it.id == photoId }
                            ?: viewModel.getPhotoById(photoId)
                        if (photo != null) {
                            val related = remember(photo.id, allPhotos) {
                                viewModel.getRelatedPhotos(photo)
                            }
                            DetailScreen(
                                photo = photo,
                                relatedPhotos = related,
                                isFavorite = favoriteIds.contains(photo.id),
                                favoriteIds = favoriteIds,
                                actionState = detailActionState,
                                onBackClick = { navController.popBackStack() },
                                onDownloadClick = { viewModel.downloadPhoto(photo) },
                                onSetWallpaper = { target -> viewModel.setWallpaper(photo, target) },
                                onShareClick = {
                                    viewModel.sharePhoto(photo) { intent ->
                                        context.startActivity(intent)
                                    }
                                },
                                onToggleFavorite = viewModel::toggleFavorite,
                                onRelatedPhotoClick = { next ->
                                    navController.navigate(PicBdRoutes.detailRoute(next.id))
                                },
                                onStoragePermissionDenied = {
                                    viewModel.emitMessage(
                                        context.getString(R.string.msg_storage_permission_needed)
                                    )
                                }
                            )
                        } else {
                            LaunchedEffect(Unit) {
                                navController.popBackStack()
                            }
                        }
                    }
                }
            }
        }

        if (showAdminLoginDialog) {
            AdminLoginDialog(
                onDismiss = { showAdminLoginDialog = false },
                onSuccess = {
                    showAdminLoginDialog = false
                    navController.navigate(PicBdRoutes.ADMIN) {
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
