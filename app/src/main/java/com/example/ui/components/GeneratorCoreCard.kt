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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import com.example.ui.theme.ActiveBadgeBg
import com.example.ui.theme.ActiveBadgeText
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SurfaceCard

@Composable
fun GeneratorCoreCard(
  stage: Int,
  activeNodesCount: Int,
  onGenerateClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(28.dp))
      .background(SurfaceCard)
      .border(1.dp, BorderOutline, RoundedCornerShape(28.dp))
      .padding(20.dp)
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
      ) {
        Box(
          modifier = Modifier
            .size(44.dp)
            .background(Primary67, RoundedCornerShape(14.dp)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = "Generator Core Icon",
            tint = Color.White,
            modifier = Modifier.size(24.dp)
          )
        }

        Box(
          modifier = Modifier
            .background(ActiveBadgeBg, CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
          Text(
            text = "ACTIVE CORE",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = ActiveBadgeText
          )
        }
      }

      Column {
        Text(
          text = "GENERATOR_CORE.exe",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1C1B1F)
        )
        Text(
          text = "Current Layer: Recursive_v${stage}.0\nRecursive Depth: $activeNodesCount nodes active.",
          fontSize = 13.sp,
          fontWeight = FontWeight.Normal,
          lineHeight = 18.sp,
          color = SecondaryText,
          modifier = Modifier.padding(top = 4.dp)
        )
      }

      Button(
        onClick = onGenerateClick,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("generate_sub_generator_btn"),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = Primary67)
      ) {
        Row(
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Add,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(18.dp)
          )
          Text(
            text = " GENERATE SUB-GENERATOR",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            color = Color.White,
            modifier = Modifier.padding(vertical = 4.dp)
          )
        }
      }
    }
  }
}
