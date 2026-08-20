package com.cleartalk.app.di

import android.content.Context
import androidx.room.Room
import com.cleartalk.app.data.local.ClearTalkDatabase
import com.cleartalk.app.data.local.ConversationDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ClearTalkDatabase {
        return Room.databaseBuilder(
            context,
            ClearTalkDatabase::class.java,
            "cleartalk_database"
        )
            .addMigrations(ClearTalkDatabase.MIGRATION_1_2)
            .fallbackToDestructiveMigration()
            .fallbackToDestructiveMigrationOnDowngrade()
            .build()
    }

    @Provides
    @Singleton
    fun provideConversationDao(database: ClearTalkDatabase): ConversationDao {
        return database.conversationDao()
    }
}
