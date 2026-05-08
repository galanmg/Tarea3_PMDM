package com.example.gamerlog.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import android.content.Context
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [GameEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GameDatabase : RoomDatabase() {

    abstract fun gameDao(): GameDao

    companion object {
        // onCreate se ejecuta SOLO la primera vez que se crea la BD, cuando se instala, vamos
        val prepopulateCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Lanzamos una corrutina para no bloquear el hilo principal
                CoroutineScope(Dispatchers.IO).launch {
                    // Insertamos los 5 juegos iniciales directamente con raw SQL porque el DAO aún no está disponible
                    db.execSQL("""
                        INSERT INTO videojuegos (titulo, genero, plataforma, estado) VALUES
                        ('Gran Turismo 4',        'carreras',         'PS2',   'Completado'),
                        ('Motor Storm',      'carreras',     'PS3',  'Abandonado'),
                        ('Hades', 'rpg',         'Switch',   'Jugando'),
                        ('Chibi-Robo',     'aventura','Gamecube', 'Pendiente'),
                        ('Helldivers II',           'Shooter',      'PS5',     'Jugando')
                    """.trimIndent())
                }
            }
        }
    }
}
