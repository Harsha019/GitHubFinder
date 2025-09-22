package com.example.githubfinder.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubfinder.data.RepoRepository
import com.example.githubfinder.data.model.RepoUiModel
import com.example.githubfinder.utils.Resource
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Created by Harsha Satyadev on 9/17/2025
 */
class MainViewModel(
    private val repository: RepoRepository
): ViewModel() {

    private val _username = MutableStateFlow("")
    private val _filterQuery = MutableStateFlow("")
    private val _isLoading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    val errorMessage: StateFlow<String?> = _error.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val repos: StateFlow<List<RepoUiModel>> = _username
        .flatMapLatest { user ->
            if (user.isBlank()) {
                flowOf(emptyList())
            } else {
                _filterQuery.flatMapLatest { query ->
                    if (query.isBlank()) repository.observeReposForUser(user)
                    else repository.searchRepos(user, query)
                }
            }
        }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setUsername(user: String) {
        _username.value = user.trim()
    }

    fun setFilter(query: String) {
        _filterQuery.value = query.trim()
    }

    fun refresh() {
        val user = _username.value
        if (user.isBlank()) return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            when (val res = repository.refreshFromNetwork(user)) {
                is Resource.Success -> {
                    _isLoading.value = false
                }
                is Resource.Error -> {
                    _isLoading.value = false
                    _error.value = res.message ?: res.throwable.message ?: "Unknown error"
                }
                else -> {
                    _isLoading.value = false
                }
            }
        }
    }
}