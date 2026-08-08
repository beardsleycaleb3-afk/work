package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import com.example.ui.theme.ActiveBadgeBg
import com.example.ui.theme.ActiveBadgeText
import com.example.ui.theme.BorderOutline
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SurfaceCard

@Composable
fun ConfigScreen(
  stage: Int,
  activeNodesCount: Int,
  onRebootKernel: () -> Unit,
  modifier: Modifier = Modifier
) {
  var speedMultiplier by remember { mutableFloatStateOf(1.0f) }
  var enableTelemetry by remember { mutableStateOf(true) }
  var enableAutoEvolve by remember { mutableStateOf(false) }

  Column(
    modifier = modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp)
      .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(24.dp))
        .background(SurfaceCard)
        .border(1.dp, BorderOutline, RoundedCornerShape(24.dp))
        .padding(20.dp)
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Memory,
            contentDescription = null,
            tint = Primary67
          )
          Text(
            text = "Kernel Diagnostics",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1C1B1F)
          )
        }

        ConfigRowItem(label = "Engine Runtime State", value = "NOMINAL (ONLINE)")
        ConfigRowItem(label = "Stage Layer Index", value = "STAGE $stage")
        ConfigRowItem(label = "Active Recursion Nodes", value = "$activeNodesCount")
        ConfigRowItem(
          label = "Clock Speed",
          value = String.format("%.1f GHz", 3.6f * speedMultiplier)
        )
      }
    }

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(24.dp))
        .background(Color.White)
        .border(1.dp, BorderSubtle, RoundedCornerShape(24.dp))
        .padding(20.dp)
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Speed,
            contentDescription = null,
            tint = Primary67
          )
          Text(
            text = "Generator Performance",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
          )
        }

        Column {
          Text(
            text = "Overclock Multiplier: ${String.format("%.1fx", speedMultiplier)}",
            fontSize = 13.sp,
            color = SecondaryText
          )
          Slider(
            value = speedMultiplier,
            onValueChange = { speedMultiplier = it },
            valueRange = 0.5f..4.0f,
            colors = SliderDefaults.colors(
              thumbColor = Primary67,
              activeTrackColor = Primary67
            )
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = "Real-time Telemetry Logs", fontSize = 14.sp)
          Switch(
            checked = enableTelemetry,
            onCheckedChange = { enableTelemetry = it }
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = "Auto-Evolve Sub-Generators", fontSize = 14.sp)
          Switch(
            checked = enableAutoEvolve,
            onCheckedChange = { enableAutoEvolve = it }
          )
        }
      }
    }

    Button(
      onClick = onRebootKernel,
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(
        containerColor = ActiveBadgeBg,
        contentColor = ActiveBadgeText
      ),
      modifier = Modifier
        .fillMaxWidth()
        .padding(top = 8.dp)
        .testTag("reboot_kernel_btn")
    ) {
      Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 6.dp)
      ) {
        Icon(
          imageVector = Icons.Default.RestartAlt,
          contentDescription = null,
          modifier = Modifier.padding(end = 6.dp)
        )
        Text(
          text = "EMERGENCY KERNEL REBOOT",
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp
        )
      }
    }
  }
}

@Composable
private fun ConfigRowItem(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(text = label, fontSize = 13.sp, color = SecondaryText)
    Text(
      text = value,
      fontSize = 13.sp,
      fontWeight = FontWeight.Bold,
      fontFamily = MonospaceFontFamily,
      color = Primary67
    )
  }
}
