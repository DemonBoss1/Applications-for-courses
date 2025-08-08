package com.example.applicationsforcourses.di

import com.example.applicationsforcourses.App
import com.example.core_local.di.LocalDataModule
import com.example.core_network.di.NetworkModule
import com.example.feature_main.di.MainFeatureModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AppModule::class,
        NetworkModule::class,
        LocalDataModule::class,
        MainFeatureModule::class
    ]
)
interface AppComponent {
    fun inject(app: App)
}