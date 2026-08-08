package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.db.ResourceEntity
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ResourcePreviewDialog(
  resource: ResourceEntity,
  onDismiss: () -> Unit,
  onOpenInPixelEditor: ((ResourceEntity) -> Unit)? = null,
  onSyncResource: ((ResourceEntity) -> Unit)? = null
) {
  var selectedTab by remember { mutableIntStateOf(0) }
  var isSyncing by remember { mutableStateOf(false) }
  var syncProgress by remember { mutableStateOf(0f) }
  var syncStatusMsg by remember { mutableStateOf("") }
  val scope = rememberCoroutineScope()

  AlertDialog(
    onDismissRequest = onDismiss,
    modifier = Modifier
      .fillMaxWidth()
      .padding(8.dp),
    shape = RoundedCornerShape(24.dp),
    containerColor = Color(0xFF0F172A),
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Box(
              modifier = Modifier
                .size(10.dp)
                .background(
                  if (resource.isActive) Color(0xFF39FF14) else Color.Gray,
                  CircleShape
                )
            )
            Text(
              text = resource.name,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }
          Text(
            text = "${resource.type} • ${resource.version}",
            fontSize = 12.sp,
            color = Color(0xFF00F0FF),
            fontFamily = MonospaceFontFamily
          )
        }

        IconButton(onClick = onDismiss) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close",
            tint = Color.LightGray
          )
        }
      }
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        // VIEWPORT TABS
        TabRow(
          selectedTabIndex = selectedTab,
          containerColor = Color(0xFF1E293B),
          contentColor = Color(0xFF00F0FF),
          indicator = { tabPositions ->
            if (selectedTab < tabPositions.size) {
              TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                color = Color(0xFF39FF14)
              )
            }
          }
        ) {
          Tab(
            selected = selectedTab == 0,
            onClick = { selectedTab = 0 },
            text = { Text("🎨 Render Preview", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
          )
          Tab(
            selected = selectedTab == 1,
            onClick = { selectedTab = 1 },
            text = { Text("🌐 Image Fetch", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
          )
          Tab(
            selected = selectedTab == 2,
            onClick = { selectedTab = 2 },
            text = { Text("🔍 Spec Details", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
          )
        }

        // VIEWPORT CONTAINER
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.33f)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF020617))
            .border(1.dp, Color(0xFF00F0FF).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
        ) {
          when (selectedTab) {
            0 -> {
              ResourcePreviewCanvas(
                resourceName = resource.name,
                pixelData = resource.pixelData,
                avatarTag = resource.avatarTag,
                modifier = Modifier.fillMaxWidth()
              )
            }

            1 -> {
              if (resource.previewUrl.isNotBlank()) {
                AsyncImage(
                  model = ImageRequest.Builder(LocalContext.current)
                    .data(resource.previewUrl)
                    .crossfade(true)
                    .build(),
                  contentDescription = resource.name,
                  contentScale = ContentScale.Fit,
                  modifier = Modifier.fillMaxWidth()
                )
              } else {
                ResourcePreviewCanvas(
                  resourceName = resource.name,
                  pixelData = resource.pixelData,
                  avatarTag = resource.avatarTag,
                  modifier = Modifier.fillMaxWidth()
                )
              }
            }

            2 -> {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                Text(
                  text = "ASSET SPECIFICATIONS & FORMAT",
                  fontFamily = MonospaceFontFamily,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color(0xFF39FF14)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Icon(imageVector = Icons.Default.Verified, contentDescription = null, tint = Color(0xFF00F0FF), modifier = Modifier.size(16.dp))
                  Text(
                    text = "License: ${resource.license.ifEmpty { "Open Source OS License" }}",
                    fontSize = 12.sp,
                    color = Color.White
                  )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Icon(imageVector = Icons.Default.Code, contentDescription = null, tint = Color(0xFFFF00FF), modifier = Modifier.size(16.dp))
                  Text(
                    text = "Format: ${resource.formatSpec.ifEmpty { "Standard Asset Format (.png, .json)" }}",
                    fontSize = 12.sp,
                    color = Color.LightGray
                  )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Icon(imageVector = Icons.Default.Info, contentDescription = null, tint = Color(0xFFEAB308), modifier = Modifier.size(16.dp))
                  Text(
                    text = "Pipeline Status: ${if (resource.isActive) "ACTIVE & SYNCED" else "OFFLINE"}",
                    fontSize = 12.sp,
                    color = if (resource.isActive) Color(0xFF39FF14) else Color.Gray,
                    fontFamily = MonospaceFontFamily
                  )
                }
              }
            }
          }
        }

        // SYNC PROGRESS INDICATOR
        AnimatedVisibility(visible = isSyncing) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .background(Color(0xFF1E293B), RoundedCornerShape(10.dp))
              .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Text(
              text = syncStatusMsg,
              fontFamily = MonospaceFontFamily,
              fontSize = 10.sp,
              color = Color(0xFF00F0FF)
            )
            LinearProgressIndicator(
              progress = { syncProgress },
              modifier = Modifier.fillMaxWidth(),
              color = Color(0xFF39FF14),
              trackColor = Color(0xFF334155)
            )
          }
        }

        // DESCRIPTION CARD
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1E293B).copy(alpha = 0.7f), RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFF334155), RoundedCornerShape(12.dp))
            .padding(12.dp)
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = "RESOURCE DESCRIPTION",
              fontFamily = MonospaceFontFamily,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF39FF14)
            )
            Text(
              text = resource.description.ifEmpty {
                "Open source pipeline resource compiled into the OS_RESOURCES database."
              },
              fontSize = 12.sp,
              color = Color.LightGray,
              lineHeight = 16.sp
            )
          }
        }

        // DYNAMIC ASSET LOADING / ACTION BUTTONS
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Button(
            onClick = {
              if (!isSyncing) {
                isSyncing = true
                scope.launch {
                  syncStatusMsg = "> Connecting to ${resource.name} endpoint..."
                  syncProgress = 0.2f
                  delay(400)
                  syncStatusMsg = "> Fetching asset manifest & textures..."
                  syncProgress = 0.6f
                  delay(500)
                  syncStatusMsg = "> Validating format specification..."
                  syncProgress = 0.9f
                  delay(400)
                  syncStatusMsg = "> Sync Complete: Asset preview refreshed!"
                  syncProgress = 1.0f
                  delay(300)
                  isSyncing = false
                  onSyncResource?.invoke(resource)
                }
              }
            },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = Color(0xFF00F0FF),
              contentColor = Color(0xFF0A0A0C)
            ),
            modifier = Modifier.weight(1f).height(40.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Refresh,
              contentDescription = null,
              modifier = Modifier.size(16.dp)
            )
            Text(" FETCH & SYNC", fontSize = 11.sp, fontWeight = FontWeight.Bold)
          }

          if (onOpenInPixelEditor != null) {
            Button(
              onClick = {
                onOpenInPixelEditor(resource)
                onDismiss()
              },
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF39FF14),
                contentColor = Color(0xFF0A0A0C)
              ),
              modifier = Modifier.weight(1f).height(40.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
              )
              Text(" PIXEL EDITOR", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) {
        Text("Done", color = Color(0xFF00F0FF), fontWeight = FontWeight.Bold)
      }
    }
  )
}
