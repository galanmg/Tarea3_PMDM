package com.example.gamerlog

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
        // Obligatorio para que Hilt funcione en toda la app
class GamerLogApp : Application()
