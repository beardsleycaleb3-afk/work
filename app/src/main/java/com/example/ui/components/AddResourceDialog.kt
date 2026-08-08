package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.Primary67

@Composable
fun AddResourceDialog(
  onDismiss: () -> Unit,
  onAddResource: (name: String, type: String, version: String) -> Unit
) {
  var name by remember { mutableStateOf("") }
  var type by remember { mutableStateOf("Assets Pipeline") }
  var version by remember { mutableStateOf("v1.0.0") }

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(24.dp),
    title = {
      Text(
        text = "Add System Resource",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
      )
    },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = name,
          onValueChange = { name = it },
          label = { Text("Resource Name (e.g. Raylib-Native)") },
          singleLine = true,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("resource_name_input")
        )

        OutlinedTextField(
          value = type,
          onValueChange = { type = it },
          label = { Text("Pipeline Category (e.g. Engine Binary)") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
          value = version,
          onValueChange = { version = it },
          label = { Text("Version Tag (e.g. v3.5.0)") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (name.isNotBlank()) {
            onAddResource(name.trim(), type.trim(), version.trim())
            onDismiss()
          }
        },
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Primary67),
        modifier = Modifier.testTag("submit_resource_btn")
      ) {
        Text("Add Pipeline")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Cancel")
      }
    }
  )
}
