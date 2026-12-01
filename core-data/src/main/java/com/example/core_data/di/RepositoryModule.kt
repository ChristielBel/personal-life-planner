package com.example.core_data.di

import com.example.core_data.repository.CalendarRepositoryImpl
import com.example.core_data.repository.TaskRepositoryImpl
import com.example.core_domain.repository.CalendarRepository
import com.example.core_domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        implementation: TaskRepositoryImpl
    ): TaskRepository

    @Binds
    @Singleton
    abstract fun bindCalendarRepository(
        implementation: CalendarRepositoryImpl
    ): CalendarRepository
}