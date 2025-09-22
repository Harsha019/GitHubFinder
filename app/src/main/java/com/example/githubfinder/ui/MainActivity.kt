package com.example.githubfinder.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.githubfinder.R
import com.example.githubfinder.navigation.Screen
import com.example.githubfinder.ui.screen.MainScreen
import com.example.githubfinder.ui.screen.RepoWebView
import org.koin.androidx.compose.koinViewModel


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            NavHost(navController, startDestination = Screen.Main.route) {
                composable(Screen.Main.route) {
                    val viewModel: MainViewModel = koinViewModel()
                    val repos by viewModel.repos.collectAsState()
                    val isLoading by viewModel.isLoading.collectAsState()
                    val error by viewModel.errorMessage.collectAsState()

                    val context = LocalContext.current
                    MainScreen(
                        repos = repos,
                        isLoading = isLoading,
                        errorMessage = error,
                        onSearchUser = {
                            if(it.isEmpty()) {
                                Toast.makeText(context, "Please enter a username", Toast.LENGTH_SHORT).show()
                            } else {
                                viewModel.setUsername(it)
                                viewModel.refresh()
                            }
                        },
                        onFilter = { viewModel.setFilter(it) },
                        onRepoClick = { url ->
//                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
//                            startActivity(intent)
                            val encoded = java.net.URLEncoder.encode(url, "UTF-8")
                            navController.navigate(Screen.WebView.createRoute(encoded))
                        }
                    )
                }

                composable(
                    Screen.WebView.route,
                    arguments = listOf(navArgument("url") { type = NavType.StringType })
                ) { backStackEntry ->
                    val encodedUrl = backStackEntry.arguments?.getString("url") ?: ""
                    val url = java.net.URLDecoder.decode(encodedUrl, "UTF-8")
                    RepoWebView(url)
                }
            }
        }
    }
}