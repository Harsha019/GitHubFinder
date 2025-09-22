package com.example.githubfinder.utils

/**
 * Created by Harsha Satyadev on 9/17/2025
 */
sealed class Resource<out T> {
    object Loading : Resource<Nothing>()
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val throwable: Throwable, val message: String? = null) : Resource<Nothing>()
}