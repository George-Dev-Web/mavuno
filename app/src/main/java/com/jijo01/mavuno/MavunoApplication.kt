package com.jijo01.mavuno

import android.app.Application
import com.jijo01.mavuno.data.AppContainer
import com.jijo01.mavuno.data.AppDataContainer

class MavunoApplication : Application() {
    /**
     * AppContainer instance used by the rest of the classes to obtain dependencies.
     * Initialized lazily when the application starts.
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        // Initialize the container with the application context
        container = AppDataContainer(this)
    }
}

