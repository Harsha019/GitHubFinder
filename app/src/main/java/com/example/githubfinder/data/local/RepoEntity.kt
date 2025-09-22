package com.example.githubfinder.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

@Entity(tableName = "repos")
data class RepoEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val repoUrl: String,
    val ownerLogin: String,
    val username: String
)