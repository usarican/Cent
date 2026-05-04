package com.ibrahimutkusarican.cent

import androidx.lifecycle.ViewModel
import com.ibrahimutkusarican.cent.core.navigation.NavigationManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    navigationManager: NavigationManager
) : ViewModel() {
    val navigationEvent = navigationManager.event
}
