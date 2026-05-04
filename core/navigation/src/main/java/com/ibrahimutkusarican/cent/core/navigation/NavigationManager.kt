package com.ibrahimutkusarican.cent.core.navigation

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

@Singleton
class NavigationManager @Inject constructor() : Navigator {

    private val _event = MutableSharedFlow<NavigationEvent>(extraBufferCapacity = 1)
    val event: SharedFlow<NavigationEvent> = _event.asSharedFlow()

    override fun navigate(route: NavigationRoute) {
        _event.tryEmit(NavigationEvent.NavigateTo(route))
    }

    override fun navigateBack() {
        _event.tryEmit(NavigationEvent.NavigateBack)
    }
}
