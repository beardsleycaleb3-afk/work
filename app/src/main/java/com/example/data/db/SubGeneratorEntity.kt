package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sub_generators")
data class SubGeneratorEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val layerIndex: Int,
  val level: Int,
  val nodeCount: Int,
  val status: String, // e.g. "ACTIVE", "EVOLVED", "STANDBY"
  val createdAt: Long = System.currentTimeMillis()
)
