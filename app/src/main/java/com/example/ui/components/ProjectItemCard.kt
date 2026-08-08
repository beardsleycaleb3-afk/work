package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeveloperMode
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ProjectEntity
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun ProjectItemCard(
  project: ProjectEntity,
  onSelectProject: (ProjectEntity) -> Unit,
  onDeleteProject: (ProjectEntity) -> Unit,
  modifier: Modifier = Modifier
) {
  val isSelected = project.isSelected

  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .background(if (isSelected) Color(0xFF0F172A) else Color.White)
      .border(
        width = if (isSelected) 2.dp else 1.dp,
        color = if (isSelected) Color(0xFF00F0FF) else BorderSubtle,
        shape = RoundedCornerShape(20.dp)
      )
      .padding(16.dp)
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
      // HEADER ROW: Title, Status Badge, Delete Button
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f)
        ) {
          Box(
            modifier = Modifier
              .size(38.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(if (isSelected) Color(0xFF00F0FF).copy(alpha = 0.2f) else Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.DeveloperMode,
              contentDescription = null,
              tint = if (isSelected) Color(0xFF00F0FF) else Primary67,
              modifier = Modifier.size(20.dp)
            )
          }

          Column {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Text(
                text = project.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else Color(0xFF1C1B1F)
              )

              if (isSelected) {
                Box(
                  modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0xFF39FF14).copy(alpha = 0.2f))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                  Text(
                    text = "ACTIVE",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF39FF14),
                    fontFamily = MonospaceFontFamily
                  )
                }
              }
            }

            Text(
              text = "${project.category} • ${project.engineVersion}",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = if (isSelected) Color(0xFF00F0FF) else Primary67
            )
          }
        }

        IconButton(
          onClick = { onDeleteProject(project) },
          modifier = Modifier.size(28.dp).testTag("delete_project_btn_${project.id}")
        ) {
          Icon(
            imageVector = Icons.Default.Delete,
            contentDescription = "Delete Configuration",
            tint = if (isSelected) Color.Gray else Color.LightGray,
            modifier = Modifier.size(18.dp)
          )
        }
      }

      // DESCRIPTION
      Text(
        text = project.description,
        fontSize = 12.sp,
        color = if (isSelected) Color.LightGray else SecondaryText,
        lineHeight = 16.sp
      )

      // SPECS BADGES
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        SpecTag(
          icon = Icons.Default.Speed,
          label = "${project.targetFps} FPS",
          isSelected = isSelected
        )
        SpecTag(
          icon = Icons.Default.Memory,
          label = "${project.clockSpeedGhz} GHz",
          isSelected = isSelected
        )
        SpecTag(
          icon = Icons.Default.Layers,
          label = "Stage ${project.stageLevel}",
          isSelected = isSelected
        )
      }

      // RENDER BACKEND & SELECT BUTTON
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Backend: ${project.renderBackend}",
          fontFamily = MonospaceFontFamily,
          fontSize = 10.sp,
          color = if (isSelected) Color(0xFF39FF14) else Color.Gray,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f)
        )

        if (isSelected) {
          Button(
            onClick = {},
            enabled = false,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
              disabledContainerColor = Color(0xFF00F0FF).copy(alpha = 0.2f),
              disabledContentColor = Color(0xFF00F0FF)
            ),
            modifier = Modifier.height(32.dp).testTag("active_project_tag_${project.id}")
          ) {
            Icon(
              imageVector = Icons.Default.CheckCircle,
              contentDescription = null,
              modifier = Modifier.size(14.dp)
            )
            Text(" RUNNING CONFIG", fontSize = 10.sp, fontWeight = FontWeight.Bold)
          }
        } else {
          Button(
            onClick = { onSelectProject(project) },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
              containerColor = Primary67,
              contentColor = Color.White
            ),
            modifier = Modifier.height(32.dp).testTag("select_project_btn_${project.id}")
          ) {
            Icon(
              imageVector = Icons.Default.FlashOn,
              contentDescription = null,
              modifier = Modifier.size(14.dp)
            )
            Text(" SWITCH TO THIS", fontSize = 10.sp, fontWeight = FontWeight.Bold)
          }
        }
      }
    }
  }
}

@Composable
private fun SpecTag(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  isSelected: Boolean
) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(4.dp),
    modifier = Modifier
      .clip(RoundedCornerShape(6.dp))
      .background(if (isSelected) Color(0xFF1E293B) else Color(0xFFF8FAFC))
      .padding(horizontal = 8.dp, vertical = 4.dp)
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = if (isSelected) Color(0xFF00F0FF) else Primary67,
      modifier = Modifier.size(12.dp)
    )
    Text(
      text = label,
      fontSize = 11.sp,
      fontWeight = FontWeight.SemiBold,
      fontFamily = MonospaceFontFamily,
      color = if (isSelected) Color.White else Color(0xFF334155)
    )
  }
}
