package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EngineDao {

  // Sub Generators
  @Query("SELECT * FROM sub_generators ORDER BY layerIndex ASC")
  fun getAllSubGenerators(): Flow<List<SubGeneratorEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertSubGenerator(subGen: SubGeneratorEntity): Long

  @Update
  suspend fun updateSubGenerator(subGen: SubGeneratorEntity)

  @Query("DELETE FROM sub_generators WHERE id = :id")
  suspend fun deleteSubGenerator(id: Long)

  @Query("DELETE FROM sub_generators")
  suspend fun clearSubGenerators()

  // Resources
  @Query("SELECT * FROM system_resources ORDER BY id ASC")
  fun getAllResources(): Flow<List<ResourceEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertResource(resource: ResourceEntity): Long

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertResources(resources: List<ResourceEntity>)

  @Update
  suspend fun updateResource(resource: ResourceEntity)

  @Query("DELETE FROM system_resources WHERE id = :id")
  suspend fun deleteResource(id: Long)

  // Console Logs
  @Query("SELECT * FROM console_logs ORDER BY id DESC LIMIT 50")
  fun getRecentConsoleLogs(): Flow<List<ConsoleLogEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertConsoleLog(log: ConsoleLogEntity)

  @Query("DELETE FROM console_logs")
  suspend fun clearConsoleLogs()
}
