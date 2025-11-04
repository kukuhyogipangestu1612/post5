package com.kukuh.post5

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PostEntity::class], version = 1, exportSchema = false)
abstract class DatabasePost : RoomDatabase() {
    abstract fun postDao(): PostDao

    companion object {
        @Volatile
        private var INSTANCE: DatabasePost? = null

        fun getInstance(context: Context): DatabasePost {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabasePost::class.java,
                    "db_post"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
