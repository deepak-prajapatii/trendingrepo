package com.trendrepo.data.remote.retrofit

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.trendrepo.data.remote.service.GitHubApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RetrofitBuilder {

    @Singleton
    @Provides
    fun providesGson() = GsonBuilder().setLenient().create()

    @Singleton
    @Provides
    fun providesOkHttp() = OkHttpClient.Builder().build()


    @Singleton
    @Provides
    fun providesRetrofit(
        gson: Gson,
        client: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.github.com/") // can be moved later to BuildConfig
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(client)
            .build()
    }

    @Singleton
    @Provides
    fun providesGithubApi(builder: Retrofit): GitHubApi {
        return builder.create(GitHubApi::class.java)
    }
}