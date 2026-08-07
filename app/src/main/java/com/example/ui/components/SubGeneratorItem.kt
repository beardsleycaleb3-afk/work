package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ElectricBolt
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.SubGeneratorEntity
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun SubGeneratorItem(
  subGen: SubGeneratorEntity,
  onEvolveClick: () -> Unit,
  onDeleteClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .background(Color.White)
      .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
      .padding(14.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.weight(1f)
      ) {
        Text(
          text = "GEN_LAYER_${subGen.layerIndex} ACTIVE",
          fontFamily = MonospaceFontFamily,
          fontSize = 11.sp,
          fontWeight = FontWeight.Bold,
          color = Primary67
        )
        Text(
          text = "Level ${subGen.level} • Nodes: ${subGen.nodeCount} • ${subGen.status}",
          fontSize = 12.sp,
          color = SecondaryText
        )
      }

      Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        OutlinedButton(
          onClick = onEvolveClick,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.testTag("evolve_btn_${subGen.layerIndex}")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            Icon(
              imageVector = Icons.Default.ElectricBolt,
              contentDescription = null,
              tint = Primary67,
              modifier = Modifier.size(14.dp)
            )
            Text(
              text = "EVOLVE",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = Primary67
            )
          }
        }

        IconButton(
          onClick = onDeleteClick,
          modifier = Modifier.size(36.dp)
        ) {
          Icon(
            imageVector = Icons.Default.Delete,
            contentDescription = "Delete sub-generator",
            tint = Color.Gray.copy(alpha = 0.6f),
            modifier = Modifier.size(18.dp)
          )
        }
      }
    }
  }
}
