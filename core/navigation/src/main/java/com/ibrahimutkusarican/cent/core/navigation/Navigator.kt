package com.ibrahimutkusarican.cent.core.navigation

interface Navigator {
    fun navigate(route: NavigationRoute)
    fun navigateBack()
}
