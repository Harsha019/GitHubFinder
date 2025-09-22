package com.example.githubfinder.di

import androidx.room.Room
import com.example.githubfinder.data.RepoRepository
import com.example.githubfinder.data.local.AppDatabase
import com.example.githubfinder.data.local.RepoDao
import com.example.githubfinder.data.network.GithubApi
import com.example.githubfinder.data.network.NetworkService
import com.example.githubfinder.ui.MainViewModel
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.compose.get
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.scope.get
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Created by Harsha Satyadev on 9/17/2025
 */

val appModule = module {

    single {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    single {
        val gson = GsonBuilder().create()
        Retrofit.Builder().baseUrl("https://api.github.com/")
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(get())
            .build()
    }

    single { get<Retrofit>().create(GithubApi::class.java) }

    single { NetworkService(get()) }

    single {
        Room.databaseBuilder( androidApplication(), AppDatabase::class.java,"app.db" ).fallbackToDestructiveMigration().build()
    }

    single { get<AppDatabase>().repoDao() as RepoDao }

    single { RepoRepository(get(), get()) }

    viewModel { MainViewModel(get()) }
}