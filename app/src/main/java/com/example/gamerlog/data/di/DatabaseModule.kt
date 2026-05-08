package com.example.gamerlog.data.di

import android.content.Context
import androidx.room.Room
import com.example.gamerlog.data.local.GameDao
import com.example.gamerlog.data.local.GameDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
        // Solo se crea UNA base de datos para toda la app
    fun provideDatabase(
        @ApplicationContext context: Context
    ): GameDatabase {
        return Room.databaseBuilder(
            context,
            GameDatabase::class.java,
            "gamerlog_database"
                // Nombre del archivo de la BD en el dispositivo
        )
        .addCallback(GameDatabase.prepopulateCallback)  // Callback obligatorio
        .build()
    }

    @Provides
    @Singleton
        // Solo un DAO para toda la app
    fun provideGameDao(database: GameDatabase): GameDao {
        return database.gameDao()
    }
}
