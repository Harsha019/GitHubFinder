package com.example.githubfinder.navigation

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object WebView : Screen("webview/{url}") {
        fun createRoute(url: String) = "webview/$url"
    }
}