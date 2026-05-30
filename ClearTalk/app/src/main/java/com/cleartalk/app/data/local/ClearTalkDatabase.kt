package com.cleartalk.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.cleartalk.app.data.local.entity.SavedConversation

@Database(
    entities = [SavedConversation::class],
    version = 2,
    exportSchema = false
)
abstract class ClearTalkDatabase : RoomDatabase() {
    abstract fun conversationDao(): ConversationDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Add UUID column with default value
                db.execSQL(
                    "ALTER TABLE saved_conversations ADD COLUMN uuid TEXT NOT NULL DEFAULT ''"
                )
                // Add score columns
                db.execSQL(
                    "ALTER TABLE saved_conversations ADD COLUMN overallScore INTEGER NOT NULL DEFAULT 0"
                )
                db.execSQL(
                    "ALTER TABLE saved_conversations ADD COLUMN completenessScore INTEGER NOT NULL DEFAULT 0"
                )
                db.execSQL(
                    "ALTER TABLE saved_conversations ADD COLUMN toneScore INTEGER NOT NULL DEFAULT 0"
                )
                db.execSQL(
                    "ALTER TABLE saved_conversations ADD COLUMN rehearsalScore INTEGER NOT NULL DEFAULT 0"
                )
                // Generate UUIDs for existing rows
                db.execSQL(
                    "UPDATE saved_conversations SET uuid = hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-' || hex(randomblob(2)) || '-' || hex(randomblob(2)) || '-' || hex(randomblob(6)) WHERE uuid = ''"
                )
            }
        }
    }
}
