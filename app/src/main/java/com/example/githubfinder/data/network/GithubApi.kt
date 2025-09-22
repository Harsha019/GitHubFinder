package com.example.githubfinder.data.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

interface GithubApi {
    @GET("users/{user}/repos")
    suspend fun getRepos(@Path("user") user: String): Response<List<ApiRepo>>
}