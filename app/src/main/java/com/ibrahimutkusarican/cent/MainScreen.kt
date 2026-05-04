package com.ibrahimutkusarican.cent

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.ibrahimutkusarican.cent.core.navigation.NavigationEvent
import com.ibrahimutkusarican.cent.core.navigation.NavigationRoute
import com.ibrahimutkusarican.cent.feature.markets.api.MarketsRoute
import com.ibrahimutkusarican.cent.feature.markets.impl.MarketsScreen
import com.ibrahimutkusarican.cent.feature.settings.api.SettingsRoute
import com.ibrahimutkusarican.cent.feature.settings.impl.SettingsScreen
import com.ibrahimutkusarican.cent.feature.trending.api.TrendingRoute
import com.ibrahimutkusarican.cent.feature.trending.impl.TrendingScreen
import com.ibrahimutkusarican.cent.feature.watchlist.api.WatchlistRoute
import com.ibrahimutkusarican.cent.feature.watchlist.impl.WatchlistScreen

@Composable
fun MainScreen(viewModel: MainViewModel = hiltViewModel()) {
    val backStack = remember { mutableStateListOf<NavigationRoute>(MarketsRoute) }

    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect { event ->
            when (event) {
                is NavigationEvent.NavigateTo -> {
                    backStack.clear()
                    backStack.add(event.route)
                }
                NavigationEvent.NavigateBack -> backStack.removeLastOrNull()
            }
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                val current = backStack.lastOrNull()
                BottomNavItem.entries.forEach { item ->
                    NavigationBarItem(
                        selected = current == item.route,
                        onClick = {
                            backStack.clear()
                            backStack.add(item.route)
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            entryProvider = entryProvider {
                entry<MarketsRoute> { MarketsScreen() }
                entry<TrendingRoute> { TrendingScreen() }
                entry<WatchlistRoute> { WatchlistScreen() }
                entry<SettingsRoute> { SettingsScreen() }
            }
        )
    }
}
