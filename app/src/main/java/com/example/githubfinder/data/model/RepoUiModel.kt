package com.example.githubfinder.data.model

import com.example.githubfinder.data.local.RepoEntity

/**
 * Created by Harsha Satyadev on 9/17/2025
 */
data class RepoUiModel(
    val id: Long,
    val name: String,
    val repoUrl: String,
    val ownerLogin: String
)
