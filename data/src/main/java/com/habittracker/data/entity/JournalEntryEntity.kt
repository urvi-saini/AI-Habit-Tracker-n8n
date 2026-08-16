package com.habittracker.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "journal_entries")
data class JournalEntryEntity(@PrimaryKey(autoGenerate = true) val id: Int = 0, val date: String, val text: String)
