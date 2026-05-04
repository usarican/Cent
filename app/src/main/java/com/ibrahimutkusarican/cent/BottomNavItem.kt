package com.ibrahimutkusarican.cent

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector
import com.ibrahimutkusarican.cent.core.navigation.NavigationRoute
import com.ibrahimutkusarican.cent.feature.markets.api.MarketsRoute
import com.ibrahimutkusarican.cent.feature.settings.api.SettingsRoute
import com.ibrahimutkusarican.cent.feature.trending.api.TrendingRoute
import com.ibrahimutkusarican.cent.feature.watchlist.api.WatchlistRoute

enum class BottomNavItem(
    val route: NavigationRoute,
    val label: String,
    val icon: ImageVector
) {
    MARKETS(MarketsRoute, "Markets", Icons.Filled.Home),
    TRENDING(TrendingRoute, "Trending", Icons.Filled.Star),
    WATCHLIST(WatchlistRoute, "Watchlist", Icons.Filled.Favorite),
    SETTINGS(SettingsRoute, "Settings", Icons.Filled.Settings)
}
