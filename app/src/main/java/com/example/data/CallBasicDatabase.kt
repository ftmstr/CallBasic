package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [TrustedContactEntity::class, GuardianEventEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CallBasicDatabase : RoomDatabase() {
    abstract fun callBasicDao(): CallBasicDao

    companion object {
        @Volatile
        private var INSTANCE: CallBasicDatabase? = null

        fun getInstance(context: Context): CallBasicDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CallBasicDatabase::class.java,
                    "callbasic_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
