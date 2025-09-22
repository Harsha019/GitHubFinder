package com.example.githubfinder.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.githubfinder.data.model.RepoUiModel

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    repos: List<RepoUiModel>,
    isLoading: Boolean,
    errorMessage: String?,
    onSearchUser: (String) -> Unit,
    onFilter: (String) -> Unit,
    onRepoClick: (String) -> Unit
) {

    var username by remember { mutableStateOf("") }
    var filterQuery by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Github Repo Search") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(padding)
        ) {

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("GitHub Username") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    onSearchUser(username)
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Fetch Repos")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = filterQuery,
                onValueChange = {
                    filterQuery = it
                    onFilter(it)
                },
                label = { Text("Filter by ID or Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (!errorMessage.isNullOrEmpty()) {
                Text(text = errorMessage ?: "", color = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.height(8.dp))
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(repos) { repo ->
                    RepoItem(repo = repo, onClick = { onRepoClick(repo.repoUrl) })
                }
            }
        }
    }
}