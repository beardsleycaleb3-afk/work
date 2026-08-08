package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dvr
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ProjectEntity
import com.example.ui.components.AddProjectDialog
import com.example.ui.components.ProjectItemCard
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun ProjectsScreen(
  projects: List<ProjectEntity>,
  activeProject: ProjectEntity?,
  onSelectProject: (ProjectEntity) -> Unit,
  onCreateProject: (name: String, category: String, description: String, renderBackend: String) -> Unit,
  onDeleteProject: (ProjectEntity) -> Unit,
  modifier: Modifier = Modifier
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }
  var showAddDialog by remember { mutableStateOf(false) }

  val categories = listOf("All", "2D Platformer", "Procedural World", "Particle & Physics", "Classic Shmup")

  val filteredProjects = projects.filter { proj ->
    val matchesSearch = proj.name.contains(searchQuery, ignoreCase = true) ||
        proj.category.contains(searchQuery, ignoreCase = true) ||
        proj.description.contains(searchQuery, ignoreCase = true)
    val matchesCategory = selectedCategory == "All" || proj.category.contains(selectedCategory, ignoreCase = true)
    matchesSearch && matchesCategory
  }

  Column(
    modifier = modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    // SCREEN HEADER
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text(
          text = "Project Browser",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1C1B1F)
        )
        Text(
          text = "Room Persistence • Local Engine Configurations",
          fontSize = 12.sp,
          color = SecondaryText
        )
      }

      Button(
        onClick = { showAddDialog = true },
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = Primary67,
          contentColor = Color.White
        ),
        modifier = Modifier.testTag("add_project_header_btn")
      ) {
        Icon(
          imageVector = Icons.Default.Add,
          contentDescription = "New Engine Config",
          modifier = Modifier.size(16.dp)
        )
        Text(" NEW CONFIG", fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }
    }

    // SEARCH BAR
    OutlinedTextField(
      value = searchQuery,
      onValueChange = { searchQuery = it },
      placeholder = { Text("Search engine configurations in Room...", fontSize = 13.sp) },
      leadingIcon = {
        Icon(
          imageVector = Icons.Default.Search,
          contentDescription = "Search",
          tint = Color.Gray
        )
      },
      singleLine = true,
      modifier = Modifier
        .fillMaxWidth()
        .testTag("search_projects_input"),
      shape = RoundedCornerShape(14.dp),
      colors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Primary67,
        unfocusedBorderColor = Color(0xFFE2E8F0)
      )
    )

    // CATEGORY FILTERS
    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      items(categories) { category ->
        val isSelected = selectedCategory == category
        FilterChip(
          selected = isSelected,
          onClick = { selectedCategory = category },
          label = { Text(category, fontSize = 12.sp) },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Primary67,
            selectedLabelColor = Color.White,
            containerColor = Color(0xFFF1F5F9),
            labelColor = Color(0xFF334155)
          )
        )
      }
    }

    // ROOM DB PERSISTENCE STATUS BADGE
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(12.dp))
        .background(Color(0xFF0F172A))
        .border(1.dp, Color(0xFF00F0FF).copy(alpha = 0.3f), RoundedCornerShape(12.dp))
        .padding(10.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Storage,
            contentDescription = null,
            tint = Color(0xFF39FF14),
            modifier = Modifier.size(16.dp)
          )
          Text(
            text = "ROOM DB TABLE: engine_projects (${projects.size} Saved)",
            fontFamily = MonospaceFontFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }

        Text(
          text = "ACTIVE: ${activeProject?.name ?: "None"}",
          fontFamily = MonospaceFontFamily,
          fontSize = 10.sp,
          color = Color(0xFF00F0FF)
        )
      }
    }

    // PROJECT CARDS LIST
    LazyColumn(
      verticalArrangement = Arrangement.spacedBy(12.dp),
      contentPadding = PaddingValues(bottom = 24.dp),
      modifier = Modifier.fillMaxSize()
    ) {
      items(filteredProjects, key = { it.id }) { project ->
        ProjectItemCard(
          project = project,
          onSelectProject = onSelectProject,
          onDeleteProject = onDeleteProject
        )
      }
    }

    // CREATE DIALOG
    if (showAddDialog) {
      AddProjectDialog(
        onDismiss = { showAddDialog = false },
        onCreateProject = onCreateProject
      )
    }
  }
}
