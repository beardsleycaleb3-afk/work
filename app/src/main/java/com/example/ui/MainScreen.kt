package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.HeaderBar
import com.example.ui.screens.AssetsScreen
import com.example.ui.screens.ConfigScreen
import com.example.ui.screens.DevelopScreen
import com.example.ui.screens.ProjectsScreen
import com.example.ui.theme.NavBackground
import com.example.ui.theme.OnSecondaryContainer
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SurfaceLight

@Composable
fun MainScreen(
  viewModel: EngineViewModel,
  modifier: Modifier = Modifier
) {
  val uiState by viewModel.uiState.collectAsState()
  var currentTab by remember { mutableIntStateOf(0) }

  Scaffold(
    modifier = modifier
      .fillMaxSize()
      .windowInsetsPadding(WindowInsets.safeDrawing),
    containerColor = SurfaceLight,
    bottomBar = {
      NavigationBar(
        containerColor = NavBackground,
        tonalElevation = 3.dp,
        modifier = Modifier
          .fillMaxWidth()
          .windowInsetsPadding(WindowInsets.navigationBars)
          .testTag("bottom_nav_bar")
      ) {
        NavigationBarItem(
          selected = currentTab == 0,
          onClick = { currentTab = 0 },
          icon = { Icon(imageVector = Icons.Default.Code, contentDescription = "Develop") },
          label = { Text("Develop", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
          colors = NavigationBarItemDefaults.colors(
            selectedIconColor = OnSecondaryContainer,
            selectedTextColor = OnSecondaryContainer,
            indicatorColor = SecondaryContainer,
            unselectedIconColor = Color.Gray,
            unselectedTextColor = Color.Gray
          ),
          modifier = Modifier.testTag("nav_develop")
        )

        NavigationBarItem(
          selected = currentTab == 1,
          onClick = { currentTab = 1 },
          icon = { Icon(imageVector = Icons.Default.Inventory2, contentDescription = "Assets") },
          label = { Text("Assets", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
          colors = NavigationBarItemDefaults.colors(
            selectedIconColor = OnSecondaryContainer,
            selectedTextColor = OnSecondaryContainer,
            indicatorColor = SecondaryContainer,
            unselectedIconColor = Color.Gray,
            unselectedTextColor = Color.Gray
          ),
          modifier = Modifier.testTag("nav_assets")
        )

        NavigationBarItem(
          selected = currentTab == 2,
          onClick = { currentTab = 2 },
          icon = { Icon(imageVector = Icons.Default.FolderSpecial, contentDescription = "Projects") },
          label = { Text("Projects", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
          colors = NavigationBarItemDefaults.colors(
            selectedIconColor = OnSecondaryContainer,
            selectedTextColor = OnSecondaryContainer,
            indicatorColor = SecondaryContainer,
            unselectedIconColor = Color.Gray,
            unselectedTextColor = Color.Gray
          ),
          modifier = Modifier.testTag("nav_projects")
        )

        NavigationBarItem(
          selected = currentTab == 3,
          onClick = { currentTab = 3 },
          icon = { Icon(imageVector = Icons.Default.Settings, contentDescription = "Config") },
          label = { Text("Config", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
          colors = NavigationBarItemDefaults.colors(
            selectedIconColor = OnSecondaryContainer,
            selectedTextColor = OnSecondaryContainer,
            indicatorColor = SecondaryContainer,
            unselectedIconColor = Color.Gray,
            unselectedTextColor = Color.Gray
          ),
          modifier = Modifier.testTag("nav_config")
        )
      }
    }
  ) { paddingValues ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
    ) {
      HeaderBar(
        stage = uiState.stage,
        activeProjectName = uiState.activeProject?.name
      )

      Box(
        modifier = Modifier
          .fillMaxSize()
          .weight(1f)
      ) {
        when (currentTab) {
          0 -> DevelopScreen(
            stage = uiState.stage,
            activeNodesCount = uiState.activeNodesCount,
            subGenerators = uiState.subGenerators,
            consoleLogs = uiState.consoleLogs,
            onGenerateSubGenerator = { viewModel.generateNextSubGenerator() },
            onEvolveSubGenerator = { viewModel.evolveGenerator(it) },
            onDeleteSubGenerator = { viewModel.removeGenerator(it) },
            onClearConsole = { viewModel.clearConsoleLogs() },
            onDiagnosticPing = { viewModel.logDiagnosticPing() }
          )

          1 -> AssetsScreen(
            resources = uiState.resources,
            onToggleActive = { viewModel.toggleResourceActive(it) },
            onAddResource = { name, type, ver -> viewModel.addNewResource(name, type, ver) },
            onSyncResource = { viewModel.syncResourceAsset(it) }
          )

          2 -> ProjectsScreen(
            projects = uiState.projects,
            activeProject = uiState.activeProject,
            onSelectProject = { viewModel.selectProject(it) },
            onCreateProject = { name, cat, desc, backend ->
              viewModel.createNewProject(name, cat, desc, backend)
            },
            onDeleteProject = { viewModel.deleteProject(it) }
          )

          3 -> ConfigScreen(
            stage = uiState.stage,
            activeNodesCount = uiState.activeNodesCount,
            onRebootKernel = { viewModel.rebootKernel() }
          )
        }
      }
    }
  }
}
