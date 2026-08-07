package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ResourceEntity
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun ResourceItemCard(
  resource: ResourceEntity,
  onToggleActive: () -> Unit,
  modifier: Modifier = Modifier
) {
  val avatarBg = parseColorHex(resource.avatarBgHex, Color(0xFFD0BCFF))
  val avatarText = parseColorHex(resource.avatarTextHex, Color(0xFF381E72))

  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .background(Color.White)
      .border(1.dp, BorderSubtle, RoundedCornerShape(20.dp))
      .clickable { onToggleActive() }
      .padding(14.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(
          modifier = Modifier
            .size(42.dp)
            .background(avatarBg, RoundedCornerShape(14.dp)),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = resource.avatarTag,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = avatarText
          )
        }

        Column {
          Text(
            text = resource.name,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1C1B1F)
          )
          Text(
            text = "${resource.version} • ${resource.type}",
            fontSize = 12.sp,
            color = SecondaryText
          )
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Box(
          modifier = Modifier
            .size(10.dp)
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
  }
}

private fun parseColorHex(hex: String, fallback: Color): Color {
  return try {
    Color(android.graphics.Color.parseColor(hex))
  } catch (e: Exception) {
    fallback
  }
}
