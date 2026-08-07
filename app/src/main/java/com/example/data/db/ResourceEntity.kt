package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "system_resources")
data class ResourceEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val name: String,
  val type: String, // "Assets Pipeline", "Engine Binary", "Art Tool", "Code Module"
  val version: String,
  val avatarTag: String, // e.g. "OG", "GC", "LS", "KR", "UN", "BL"
  val avatarBgHex: String, // Hex color e.g. "#D0BCFF"
  val avatarTextHex: String, // Hex color e.g. "#381E72"
  val isActive: Boolean = true,
  val pixelData: String? = null, // Comma-separated hex color values for 16x16 grid
  val description: String = "",
  val license: String = "",
  val formatSpec: String = "",
  val previewUrl: String = ""
)
