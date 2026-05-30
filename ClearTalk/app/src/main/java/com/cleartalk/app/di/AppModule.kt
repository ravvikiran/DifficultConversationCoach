package com.cleartalk.app.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * App-level Hilt module.
 * ScriptEngine, ToneChecker, and RehearsalEngine are provided via constructor injection
 * (they use @Inject constructor + @Singleton directly on the class).
 * Database-related bindings are in DatabaseModule.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule
