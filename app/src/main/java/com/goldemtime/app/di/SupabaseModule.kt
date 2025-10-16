package com.goldemtime.app.di

import com.goldemtime.app.data.supabase.SupabaseClient
import com.goldemtime.app.data.supabase.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {

    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClient {
        return SupabaseClient()
    }

    @Provides
    @Singleton
    fun provideSupabaseUserRepository(supabaseClient: SupabaseClient): SimpleSupabaseUserRepository {
        return SimpleSupabaseUserRepository(supabaseClient)
    }

    @Provides
    @Singleton
    fun provideSupabaseHabitRepository(supabaseClient: SupabaseClient): SimpleSupabaseHabitRepository {
        return SimpleSupabaseHabitRepository(supabaseClient)
    }

    @Provides
    @Singleton
    fun provideSupabaseAppUsageRepository(supabaseClient: SupabaseClient): SimpleSupabaseAppUsageRepository {
        return SimpleSupabaseAppUsageRepository(supabaseClient)
    }

    @Provides
    @Singleton
    fun provideSupabaseBlockScheduleRepository(supabaseClient: SupabaseClient): SimpleSupabaseBlockScheduleRepository {
        return SimpleSupabaseBlockScheduleRepository(supabaseClient)
    }

}
