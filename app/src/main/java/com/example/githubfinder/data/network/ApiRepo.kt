package com.example.githubfinder.data.network

import com.google.gson.annotations.SerializedName

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

data class ApiRepo(
    val id: Long,
    val name: String,
    @SerializedName("html_url") val html_url: String,
    val owner: Owner?
)

data class Owner(
    val login: String?
)