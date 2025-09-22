package com.example.githubfinder.data.network

import com.example.githubfinder.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

class NetworkService(private val api: GithubApi) {
    suspend fun fetchRepos(username: String): Resource<List<ApiRepo>> {
        return withContext(Dispatchers.IO) {
            try {
                val resp = api.getRepos(username)
                if (resp.isSuccessful) {
                    val body = resp.body() ?: emptyList()
                    Resource.Success(body)
                } else {
                    val msg = when (resp.code()) {
                        404 -> "User '$username' not found"
                        429 -> "Rate limit exceeded. Try again later."
                        else -> "HTTP ${resp.code()} ${resp.message()}"
                    }
                    Resource.Error(HttpException(resp), msg)
                }
            } catch (e: IOException) {
                Resource.Error(e, "Network error: Check your connection")
            } catch (e: Exception) {
                Resource.Error(e, "Unknown error: ${e.localizedMessage}")
            }
        }
    }
}