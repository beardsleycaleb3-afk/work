package com.example.data.repository

import com.example.data.db.ConsoleLogEntity
import com.example.data.db.EngineDao
import com.example.data.db.ProjectEntity
import com.example.data.db.ResourceEntity
import com.example.data.db.SubGeneratorEntity
import kotlinx.coroutines.flow.Flow

class EngineRepository(private val engineDao: EngineDao) {

  val allSubGenerators: Flow<List<SubGeneratorEntity>> = engineDao.getAllSubGenerators()
  val allResources: Flow<List<ResourceEntity>> = engineDao.getAllResources()
  val recentConsoleLogs: Flow<List<ConsoleLogEntity>> = engineDao.getRecentConsoleLogs()
  val allProjects: Flow<List<ProjectEntity>> = engineDao.getAllProjects()

  suspend fun selectProject(project: ProjectEntity) {
    engineDao.deselectAllProjects()
    engineDao.selectProjectById(project.id)
    logSystemMessage("> [PROJECT BROWSER] Switched engine configuration to '${project.name}' (${project.category}).")
  }

  suspend fun createProject(
    name: String,
    category: String,
    description: String,
    renderBackend: String,
    engineVersion: String = "v1.0.0-custom"
  ): Long {
    val newProj = ProjectEntity(
      name = name,
      category = category,
      description = description,
      renderBackend = renderBackend,
      engineVersion = engineVersion,
      isSelected = true
    )
    engineDao.deselectAllProjects()
    val id = engineDao.insertProject(newProj)
    logSystemMessage("> [PROJECT BROWSER] Created and selected new Engine Configuration: '$name'")
    return id
  }

  suspend fun deleteProject(id: Long, projectName: String) {
    engineDao.deleteProject(id)
    logSystemMessage("> [PROJECT BROWSER] Deleted Engine Configuration '$projectName' (#$id).")
  }

  suspend fun addSubGenerator(layerIndex: Int): Long {
    val subGen = SubGeneratorEntity(
      layerIndex = layerIndex,
      level = 1,
      nodeCount = layerIndex * 4,
      status = "ACTIVE"
    )
    val newId = engineDao.insertSubGenerator(subGen)
    logSystemMessage("> Generated Sub-Generator Layer $layerIndex (Nodes: ${layerIndex * 4})")
    return newId
  }

  suspend fun evolveSubGenerator(subGen: SubGeneratorEntity) {
    val updated = subGen.copy(
      level = subGen.level + 1,
      nodeCount = subGen.nodeCount + 6,
      status = "EVOLVED L${subGen.level + 1}"
    )
    engineDao.updateSubGenerator(updated)
    logSystemMessage("> Evolved Generator Layer ${subGen.layerIndex} to Level ${updated.level} (Nodes: ${updated.nodeCount})")
  }

  suspend fun deleteSubGenerator(id: Long) {
    engineDao.deleteSubGenerator(id)
    logSystemMessage("> Sub-Generator node #$id terminated.")
  }

  suspend fun toggleResourceActive(resource: ResourceEntity) {
    val updated = resource.copy(isActive = !resource.isActive)
    engineDao.updateResource(updated)
    val statusText = if (updated.isActive) "Activated" else "Deactivated"
    logSystemMessage("> $statusText resource pipeline: ${resource.name}")
  }

  suspend fun addResource(name: String, type: String, version: String): Long {
    val avatarTag = name.take(2).uppercase()
    val newRes = ResourceEntity(
      name = name,
      type = type,
      version = version,
      avatarTag = avatarTag,
      avatarBgHex = "#EADDFF",
      avatarTextHex = "#21005D",
      isActive = true
    )
    val id = engineDao.insertResource(newRes)
    logSystemMessage("> Added custom open-source resource: $name ($type)")
    return id
  }

  suspend fun addPixelArtResource(
    name: String,
    type: String,
    version: String,
    pixelData: String
  ): Long {
    val avatarTag = name.take(2).uppercase()
    val newRes = ResourceEntity(
      name = name,
      type = type,
      version = version,
      avatarTag = avatarTag,
      avatarBgHex = "#39FF14",
      avatarTextHex = "#0A0A0C",
      isActive = true,
      pixelData = pixelData
    )
    val id = engineDao.insertResource(newRes)
    logSystemMessage("> Compiled 2D Pixel Asset: '$name' into OS_RESOURCES pipeline.")
    return id
  }

  suspend fun logSystemMessage(msg: String) {
    engineDao.insertConsoleLog(ConsoleLogEntity(message = msg))
  }

  suspend fun clearLogs() {
    engineDao.clearConsoleLogs()
    engineDao.insertConsoleLog(ConsoleLogEntity(message = "> Console log memory flushed."))
  }

  suspend fun resetAll() {
    engineDao.clearSubGenerators()
    engineDao.clearConsoleLogs()
    engineDao.insertSubGenerator(SubGeneratorEntity(layerIndex = 1, level = 1, nodeCount = 4, status = "ACTIVE"))
    logSystemMessage("> Engine Kernel reboot complete. Stage reset to 1.")
  }
}
