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
  version = 2,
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
            avatarBgHex = "#D0BCFF",
            avatarTextHex = "#381E72",
            isActive = true
          ),
          ResourceEntity(
            name = "Godot-Core",
            type = "Engine Binary",
            version = "v4.0.0",
            avatarTag = "GC",
            avatarBgHex = "#F2B8B5",
            avatarTextHex = "#B3261E",
            isActive = true
          ),
          ResourceEntity(
            name = "LibreSprite",
            type = "2D Digital Art",
            version = "v1.1.0",
            avatarTag = "LS",
            avatarBgHex = "#C4EED0",
            avatarTextHex = "#074E28",
            isActive = true
          ),
          ResourceEntity(
            name = "Krita-API",
            type = "Paint Software",
            version = "v5.2.2",
            avatarTag = "KR",
            avatarBgHex = "#C2E7FF",
            avatarTextHex = "#001D35",
            isActive = true
          ),
          ResourceEntity(
            name = "Unity-Assets",
            type = "3D Model Pipeline",
            version = "v2023.2",
            avatarTag = "UN",
            avatarBgHex = "#EADDFF",
            avatarTextHex = "#21005D",
            isActive = false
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
