package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.db.ConsoleLogEntity
import com.example.data.db.ResourceEntity
import com.example.data.db.SubGeneratorEntity
import com.example.data.repository.EngineRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class EngineUiState(
  val subGenerators: List<SubGeneratorEntity> = emptyList(),
  val resources: List<ResourceEntity> = emptyList(),
  val consoleLogs: List<ConsoleLogEntity> = emptyList(),
  val stage: Int = 1,
  val activeNodesCount: Int = 0,
  val clockSpeedMhz: Double = 3.6,
  val selectedTab: Int = 0, // 0: Develop, 1: Assets, 2: Config
  val selectedResourceCategory: String = "All",
  val searchResourceQuery: String = "",
  val isDarkTerminalMode: Boolean = true
)

class EngineViewModel(application: Application) : AndroidViewModel(application) {

  private val repository: EngineRepository

  init {
    val dao = AppDatabase.getDatabase(application).engineDao()
    repository = EngineRepository(dao)
  }

  val uiState: StateFlow<EngineUiState> = combine(
    repository.allSubGenerators,
    repository.allResources,
    repository.recentConsoleLogs
  ) { subGens, resList, logs ->
    val stage = (subGens.maxOfOrNull { it.layerIndex } ?: 0) + 1
    val totalNodes = 12 + subGens.sumOf { it.nodeCount }

    EngineUiState(
      subGenerators = subGens,
      resources = resList,
      consoleLogs = logs,
      stage = stage,
      activeNodesCount = totalNodes
    )
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5000),
    initialValue = EngineUiState()
  )

  fun selectTab(tabIndex: Int) {
    _tabSelection = tabIndex
  }

  private var _tabSelection: Int = 0
  fun getSelectedTab(): Int = _tabSelection

  fun generateNextSubGenerator() {
    viewModelScope.launch {
      val currentMaxLayer = uiState.value.subGenerators.maxOfOrNull { it.layerIndex } ?: 0
      val nextLayer = currentMaxLayer + 1
      repository.addSubGenerator(nextLayer)
    }
  }

  fun evolveGenerator(subGen: SubGeneratorEntity) {
    viewModelScope.launch {
      repository.evolveSubGenerator(subGen)
    }
  }

  fun removeGenerator(id: Long) {
    viewModelScope.launch {
      repository.deleteSubGenerator(id)
    }
  }

  fun toggleResourceActive(resource: ResourceEntity) {
    viewModelScope.launch {
      repository.toggleResourceActive(resource)
    }
  }

  fun addNewResource(name: String, type: String, version: String) {
    viewModelScope.launch {
      repository.addResource(name, type, version)
    }
  }

  fun syncResourceAsset(resource: ResourceEntity) {
    viewModelScope.launch {
      repository.logSystemMessage("> [OS_RESOURCES] Synced latest asset pack for ${resource.name} (${resource.version})")
    }
  }

  fun logDiagnosticPing() {
    viewModelScope.launch {
      repository.logSystemMessage("> [PING] System diagnostic OK. Memory bandwidth: 128 GB/s.")
    }
  }

  fun clearConsoleLogs() {
    viewModelScope.launch {
      repository.clearLogs()
    }
  }

  fun rebootKernel() {
    viewModelScope.launch {
      repository.resetAll()
    }
  }
}
