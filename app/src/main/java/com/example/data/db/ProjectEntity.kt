package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "engine_projects")
data class ProjectEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val name: String,
  val category: String,
  val description: String,
  val engineVersion: String = "v4.2.0-custom",
  val targetFps: Int = 60,
  val stageLevel: Int = 1,
  val clockSpeedGhz: Float = 3.6f,
  val renderBackend: String = "Vulkan 2D/3D",
  val isSelected: Boolean = false,
  val createdAtTimestamp: Long = System.currentTimeMillis()
)
