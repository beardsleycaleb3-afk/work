package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ResourceEntity
import com.example.ui.components.AddResourceDialog
import com.example.ui.components.ResourceItemCard
import com.example.ui.components.ResourcePreviewDialog
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun AssetsScreen(
  resources: List<ResourceEntity>,
  onToggleActive: (ResourceEntity) -> Unit,
  onAddResource: (name: String, type: String, version: String) -> Unit,
  onOpenInPixelEditor: ((ResourceEntity) -> Unit)? = null,
  onSyncResource: ((ResourceEntity) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }
  var showAddDialog by remember { mutableStateOf(false) }
  var previewResource by remember { mutableStateOf<ResourceEntity?>(null) }

  val categories = listOf("All", "Assets Pipeline", "Engine Binary", "Art Tool", "3D Model Pipeline")

  val filteredResources = resources.filter { res ->
    val matchesSearch = res.name.contains(searchQuery, ignoreCase = true) ||
      res.type.contains(searchQuery, ignoreCase = true)
    val matchesCategory = selectedCategory == "All" || res.type.equals(selectedCategory, ignoreCase = true)
    matchesSearch && matchesCategory
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = Color.Transparent,
    floatingActionButton = {
      FloatingActionButton(
        onClick = { showAddDialog = true },
        shape = CircleShape,
        containerColor = Primary67,
        contentColor = Color.White,
        modifier = Modifier.testTag("add_resource_fab")
      ) {
        Icon(
          imageVector = Icons.Default.Add,
          contentDescription = "Add Open Source Resource"
        )
      }
    }
  ) { paddingValues ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(horizontal = 16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "OS_RESOURCES Window",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1C1B1F)
          )
          Text(
            text = "Open Source Asset Previews & Engine Pipelines",
            fontSize = 12.sp,
            color = SecondaryText
          )
        }

        Text(
          text = "${filteredResources.count { it.isActive }}/${filteredResources.size} Active",
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = Primary67
        )
      }

      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        placeholder = { Text("Search asset tools or engines...") },
        leadingIcon = {
          Icon(imageVector = Icons.Default.Search, contentDescription = null)
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
      )

      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(categories) { category ->
          val isSelected = selectedCategory == category
          FilterChip(
            selected = isSelected,
            onClick = { selectedCategory = category },
            label = { Text(category) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = Primary67,
              selectedLabelColor = Color.White
            )
          )
        }
      }

      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.weight(1f)
      ) {
        items(filteredResources, key = { it.id }) { resource ->
          ResourceItemCard(
            resource = resource,
            onToggleActive = { onToggleActive(resource) },
            onOpenPreview = { previewResource = it }
          )
        }
      }
    }

    if (showAddDialog) {
      AddResourceDialog(
        onDismiss = { showAddDialog = false },
        onAddResource = onAddResource
      )
    }

    previewResource?.let { res ->
      ResourcePreviewDialog(
        resource = res,
        onDismiss = { previewResource = null },
        onOpenInPixelEditor = onOpenInPixelEditor,
        onSyncResource = onSyncResource
      )
    }
  }
}

