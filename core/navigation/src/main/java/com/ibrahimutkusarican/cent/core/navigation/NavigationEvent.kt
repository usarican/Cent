package com.ibrahimutkusarican.cent.core.navigation

sealed class NavigationEvent {
    data class NavigateTo(val route: NavigationRoute) : NavigationEvent()
    data object NavigateBack : NavigationEvent()
}
