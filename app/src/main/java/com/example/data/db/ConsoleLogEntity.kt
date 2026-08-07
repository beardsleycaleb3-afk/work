package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "console_logs")
data class ConsoleLogEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val message: String,
  val timestamp: Long = System.currentTimeMillis()
)
