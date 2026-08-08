package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ResourceEntity
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun ResourceItemCard(
  resource: ResourceEntity,
  onToggleActive: () -> Unit,
  onOpenPreview: (ResourceEntity) -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .background(Color.White)
      .border(1.dp, BorderSubtle, RoundedCornerShape(20.dp))
      .padding(14.dp)
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f)
        ) {
          // LIVE ASSET PREVIEW THUMBNAIL CANVAS (64x64)
          Box(
            modifier = Modifier
              .size(68.dp)
              .clip(RoundedCornerShape(14.dp))
              .clickable { onOpenPreview(resource) }
              .testTag("resource_preview_thumb_${resource.id}")
          ) {
            ResourcePreviewCanvas(
              resourceName = resource.name,
              pixelData = resource.pixelData,
              avatarTag = resource.avatarTag,
              modifier = Modifier.size(68.dp)
            )
          }

          Column(modifier = Modifier.weight(1f)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Text(
                text = resource.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1C1B1F)
              )
              if (resource.license.isNotBlank()) {
                Box(
                  modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFFE2E8F0))
                    .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                  Text(
                    text = resource.license,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF475569)
                  )
                }
              }
            }

            Text(
              text = "${resource.version} • ${resource.type}",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = Primary67
            )

            if (resource.description.isNotBlank()) {
              Text(
                text = resource.description,
                fontSize = 11.sp,
                color = SecondaryText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 14.sp,
                modifier = Modifier.padding(top = 2.dp)
              )
            }
          }
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Box(
            modifier = Modifier
              .size(8.dp)
              .background(
                if (resource.isActive) Color(0xFF22C55E) else Color.LightGray,
                CircleShape
              )
          )

          Switch(
            checked = resource.isActive,
            onCheckedChange = { onToggleActive() },
            colors = SwitchDefaults.colors(
              checkedThumbColor = Color.White,
              checkedTrackColor = Primary67
            )
          )
        }
      }

      // PREVIEW & INSPECT ACTION ROW
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (resource.formatSpec.isNotBlank()) "Format: ${resource.formatSpec}" else "OS Pipeline Resource",
          fontFamily = MonospaceFontFamily,
          fontSize = 10.sp,
          color = Color.Gray,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f)
        )

        OutlinedButton(
          onClick = { onOpenPreview(resource) },
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier
            .height(30.dp)
            .testTag("open_preview_btn_${resource.id}")
        ) {
          Icon(
            imageVector = Icons.Default.Visibility,
            contentDescription = "View Preview",
            tint = Primary67,
            modifier = Modifier.size(12.dp)
          )
          Text(
            text = " VIEW PREVIEW",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Primary67
          )
        }
      }
    }
  }
}

