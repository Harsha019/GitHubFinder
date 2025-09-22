package com.example.githubfinder.data

import com.example.githubfinder.data.local.RepoDao
import com.example.githubfinder.data.local.RepoEntity
import com.example.githubfinder.data.model.RepoUiModel
import com.example.githubfinder.data.network.NetworkService
import com.example.githubfinder.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

/**
 * Created by Harsha Satyadev on 9/17/2025
 */
class RepoRepository(
    private val network: NetworkService,
    private val dao: RepoDao
) {

    fun observeReposForUser(username: String): Flow<List<RepoUiModel>> =
        dao.getReposForUserFlow(username).map { list ->
            list.map { it.toUiModel() }
        }

    fun searchRepos(username: String, query: String): Flow<List<RepoUiModel>> =
        dao.searchRepos(username, query).map { list ->
            list.map { it.toUiModel() }
        }

    suspend fun refreshFromNetwork(username: String): Resource<Unit> {
        return withContext(Dispatchers.IO) {
            when (val res = network.fetchRepos(username)) {
                is Resource.Success -> {
                    val apiList = res.data
                    val entities = apiList.map { api ->
                        RepoEntity(
                            id = api.id,
                            name = api.name,
                            repoUrl = api.html_url,
                            ownerLogin = api.owner?.login ?: "",
                            username = username
                        )
                    }
                    dao.deleteForUser(username)
                    dao.insertAll(entities)
                    Resource.Success(Unit)
                }
                is Resource.Error -> Resource.Error(res.throwable, res.message)
                is Resource.Loading -> Resource.Error(Exception("Unexpected loading"), "Unexpected")
            }
        }
    }
}

private fun RepoEntity.toUiModel() = RepoUiModel(
    id = this.id,
    name = this.name,
    repoUrl = this.repoUrl,
    ownerLogin = this.ownerLogin
)

