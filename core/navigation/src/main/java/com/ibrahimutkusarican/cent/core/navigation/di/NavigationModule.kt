package com.ibrahimutkusarican.cent.core.navigation.di

import com.ibrahimutkusarican.cent.core.navigation.NavigationManager
import com.ibrahimutkusarican.cent.core.navigation.Navigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NavigationModule {

    @Binds
    @Singleton
    abstract fun bindNavigator(impl: NavigationManager): Navigator
}
