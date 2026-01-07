package com.trendrepo.data.di

import com.trendrepo.data.repository.GithubRepositoryImpl
import com.trenrepo.domain.repository.GithubRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {

    @Singleton
    @Binds
    abstract fun bindGithubRepo(impl: GithubRepositoryImpl): GithubRepository
}