package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
  entities = [SubGeneratorEntity::class, ResourceEntity::class, ConsoleLogEntity::class],
  version = 3,
  exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

  abstract fun engineDao(): EngineDao

  companion object {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          AppDatabase::class.java,
          "meta_dev_engine.db"
        )
          .fallbackToDestructiveMigration()
          .addCallback(DatabaseCallback(context.applicationContext))
          .build()
        INSTANCE = instance
        instance
      }
    }

    private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
      override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        INSTANCE?.let { database ->
          CoroutineScope(Dispatchers.IO).launch {
            populateInitialData(database.engineDao())
          }
        }
      }

      private suspend fun populateInitialData(dao: EngineDao) {
        // Initial Sub-Generators
        dao.insertSubGenerator(
          SubGeneratorEntity(layerIndex = 1, level = 1, nodeCount = 4, status = "ACTIVE")
        )
        dao.insertSubGenerator(
          SubGeneratorEntity(layerIndex = 2, level = 1, nodeCount = 8, status = "ACTIVE")
        )

        // Initial Open Source Resources matching the prompt design
        val defaultResources = listOf(
          ResourceEntity(
            name = "OpenGameArt",
            type = "Assets Pipeline",
            version = "v2.4.1",
            avatarTag = "OG",
            avatarBgHex = "#3B82F6",
            avatarTextHex = "#FFFFFF",
            isActive = true,
            description = "Open-source 2D/3D sprite repository & tilemap asset library. Contains 16x16 terrain tiles, character spritesheets, item pickups, and sound effects.",
            license = "CC0 Public Domain / CC-BY 3.0",
            formatSpec = "16x16 PNG Tilemaps & Animated Spritesheets",
            previewUrl = "https://raw.githubusercontent.com/godotengine/godot-demo-projects/master/2d/finite_state_machine/player/player.png"
          ),
          ResourceEntity(
            name = "Godot-Core",
            type = "Engine Binary",
            version = "v4.0.0",
            avatarTag = "GC",
            avatarBgHex = "#478CBF",
            avatarTextHex = "#FFFFFF",
            isActive = true,
            description = "Cross-platform 2D & 3D game engine node scene graph & GDScript runtime binary. Includes Vulkan rasterizer and tilemap editor.",
            license = "MIT License",
            formatSpec = ".TSCN Scene Graph, GDScript, Vulkan 2D/3D",
            previewUrl = "https://raw.githubusercontent.com/godotengine/godot/master/icon.png"
          ),
          ResourceEntity(
            name = "LibreSprite",
            type = "2D Digital Art",
            version = "v1.1.0",
            avatarTag = "LS",
            avatarBgHex = "#10B981",
            avatarTextHex = "#FFFFFF",
            isActive = true,
            description = "Open-source animated pixel art editor & sprite tool. Features multi-layer timeline, onion-skin tracing, indexed color palettes, and tilemap export.",
            license = "GPLv2 License",
            formatSpec = ".ASE / .ASEPRITE Multi-layer Pixel Animation",
            previewUrl = "https://raw.githubusercontent.com/LibreSprite/LibreSprite/master/data/icons/libre-sprite.png"
          ),
          ResourceEntity(
            name = "Krita-API",
            type = "Paint Software",
            version = "v5.2.2",
            avatarTag = "KR",
            avatarBgHex = "#8B5CF6",
            avatarTextHex = "#FFFFFF",
            isActive = true,
            description = "Professional digital painting & raster graphics suite. Offers brush engine scriptable APIs, vector path tools, and color management pipelines.",
            license = "GPLv3 License",
            formatSpec = ".ORA OpenRaster Canvas & Scripting API",
            previewUrl = "https://raw.githubusercontent.com/KDE/krita/master/krita/pics/app/512-apps-krita.png"
          ),
          ResourceEntity(
            name = "Unity-Assets",
            type = "3D Model Pipeline",
            version = "v2023.2",
            avatarTag = "UN",
            avatarBgHex = "#6366F1",
            avatarTextHex = "#FFFFFF",
            isActive = false,
            description = "3D mesh model converter, material shader compiler, and low-poly asset pack pipeline with PBR textures.",
            license = "Unity Asset Store / Standard EULA",
            formatSpec = ".FBX / .GLTF 3D Mesh, PBR Material Shaders",
            previewUrl = "https://raw.githubusercontent.com/KhronosGroup/glTF-Sample-Models/master/2.0/Duck/glTF-PNG/Duck_baseColor.png"
          )
        )
        dao.insertResources(defaultResources)

        // Initial Console Logs
        dao.insertConsoleLog(ConsoleLogEntity(message = "> Booting Mobile Dev Environment..."))
        dao.insertConsoleLog(ConsoleLogEntity(message = "> All systems nominal."))
        dao.insertConsoleLog(ConsoleLogEntity(message = "> Initializing kernel..."))
        dao.insertConsoleLog(ConsoleLogEntity(message = "> Mapping recursive nodes at depth 2..."))
        dao.insertConsoleLog(ConsoleLogEntity(message = "> Success: New sub-generator instantiated."))
      }
    }
  }
}
