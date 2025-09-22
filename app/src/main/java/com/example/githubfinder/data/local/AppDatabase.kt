package com.example.githubfinder.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Created by Harsha Satyadev on 9/17/2025
 */
@Database(entities = [RepoEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun repoDao(): RepoDao
}