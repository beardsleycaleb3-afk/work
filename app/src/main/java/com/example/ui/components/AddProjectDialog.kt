package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67

@Composable
fun AddProjectDialog(
  onDismiss: () -> Unit,
  onCreateProject: (name: String, category: String, description: String, renderBackend: String) -> Unit
) {
  var name by remember { mutableStateOf("") }
  var category by remember { mutableStateOf("2D Game Engine") }
  var description by remember { mutableStateOf("") }
  var renderBackend by remember { mutableStateOf("Vulkan 2D/3D Raster") }

  val categoryOptions = listOf(
    "2D Game Engine",
    "Procedural World Engine",
    "Particle & Physics Engine",
    "3D Voxel Engine",
    "Custom Shader Pipeline"
  )

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(20.dp),
    containerColor = Color(0xFF0F172A),
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "Create Engine Config",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
          Text(
            text = "PERSISTED TO ROOM DB",
            fontSize = 10.sp,
            color = Color(0xFF39FF14),
            fontFamily = MonospaceFontFamily
          )
        }
        IconButton(onClick = onDismiss) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close",
            tint = Color.Gray
          )
        }
      }
    },
    text = {
      Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        OutlinedTextField(
          value = name,
          onValueChange = { name = it },
          label = { Text("Project Name", color = Color.LightGray) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("add_project_name_input"),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF00F0FF),
            unfocusedBorderColor = Color(0xFF334155),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
          )
        )

        OutlinedTextField(
          value = category,
          onValueChange = { category = it },
          label = { Text("Engine Category", color = Color.LightGray) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("add_project_category_input"),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF00F0FF),
            unfocusedBorderColor = Color(0xFF334155),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
          )
        )

        OutlinedTextField(
          value = description,
          onValueChange = { description = it },
          label = { Text("Engine Description / Specs", color = Color.LightGray) },
          maxLines = 3,
          modifier = Modifier.fillMaxWidth().testTag("add_project_desc_input"),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF00F0FF),
            unfocusedBorderColor = Color(0xFF334155),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
          )
        )

        OutlinedTextField(
          value = renderBackend,
          onValueChange = { renderBackend = it },
          label = { Text("Render Backend (e.g. Vulkan, OpenGL)", color = Color.LightGray) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("add_project_backend_input"),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF00F0FF),
            unfocusedBorderColor = Color(0xFF334155),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
          )
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (name.isNotBlank()) {
            onCreateProject(
              name.trim(),
              category.ifBlank { "General Engine" },
              description.ifBlank { "Custom user-configured engine pipeline." },
              renderBackend.ifBlank { "Vulkan 2D/3D" }
            )
            onDismiss()
          }
        },
        enabled = name.isNotBlank(),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = Color(0xFF00F0FF),
          contentColor = Color(0xFF0A0A0C)
        ),
        modifier = Modifier.testTag("save_project_btn")
      ) {
        Icon(imageVector = Icons.Default.Add, contentDescription = null)
        Text(" CREATE & STORE", fontWeight = FontWeight.Bold, fontSize = 12.sp)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Cancel", color = Color.Gray)
      }
    }
  )
}
