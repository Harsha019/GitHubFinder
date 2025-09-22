package com.example.githubfinder.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

@Dao
interface RepoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(repos: List<RepoEntity>)

    @Query("SELECT * FROM repos WHERE username = :username")
    fun getReposForUserFlow(username: String): Flow<List<RepoEntity>>

    @Query("""
        SELECT * FROM repos
        WHERE username = :username
        AND (name LIKE '%' || :query || '%' OR CAST(id AS TEXT) LIKE '%' || :query || '%')
    """)
    fun searchRepos(username: String, query: String): Flow<List<RepoEntity>>

    @Query("DELETE FROM repos WHERE username = :username")
    suspend fun deleteForUser(username: String)
}