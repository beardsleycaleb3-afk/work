package com.example.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ConsoleLogEntity
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonGreenLight
import com.example.ui.theme.TerminalBg

@Composable
fun SystemConsoleBox(
  logs: List<ConsoleLogEntity>,
  onClearLogs: () -> Unit,
  onDiagnosticPing: () -> Unit,
  modifier: Modifier = Modifier
) {
  val listState = rememberLazyListState()

  // Auto-scroll to bottom on new log entry
  LaunchedEffect(logs.size) {
    if (logs.isNotEmpty()) {
      listState.animateScrollToItem(logs.size - 1)
    }
  }

  // Blinking cursor animation
  val infiniteTransition = rememberInfiniteTransition(label = "cursor")
  val cursorAlpha by infiniteTransition.animateFloat(
    initialValue = 0.2f,
    targetValue = 1.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(500),
      repeatMode = RepeatMode.Reverse
    ),
    label = "cursorAlpha"
  )

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(180.dp)
      .clip(RoundedCornerShape(20.dp))
      .background(TerminalBg)
      .padding(12.dp)
  ) {
    Column {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.Terminal,
            contentDescription = null,
            tint = NeonGreen,
            modifier = Modifier.size(16.dp)
          )
          Text(
            text = "SYSTEM_CONSOLE",
            fontFamily = MonospaceFontFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = NeonGreen.copy(alpha = 0.9f),
            letterSpacing = 1.sp
          )
        }

        Row(
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(
            onClick = onDiagnosticPing,
            modifier = Modifier.size(24.dp)
          ) {
            Box(
              modifier = Modifier
                .size(8.dp)
                .background(Color(0xFFFBBF24), CircleShape)
            )
          }

          IconButton(
            onClick = onClearLogs,
            modifier = Modifier
              .size(28.dp)
              .testTag("clear_console_btn")
          ) {
            Icon(
              imageVector = Icons.Default.CleaningServices,
              contentDescription = "Clear Console",
              tint = NeonGreenLight.copy(alpha = 0.7f),
              modifier = Modifier.size(14.dp)
            )
          }
        }
      }

      LazyColumn(
        state = listState,
        verticalArrangement = Arrangement.spacedBy(3.dp),
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 8.dp)
      ) {
        items(logs.reversed(), key = { it.id }) { logItem ->
          Text(
            text = logItem.message,
            fontFamily = MonospaceFontFamily,
            fontSize = 11.sp,
            lineHeight = 15.sp,
            color = NeonGreenLight
          )
        }

        item {
          Text(
            text = "> _",
            fontFamily = MonospaceFontFamily,
            fontSize = 11.sp,
            color = NeonGreen,
            modifier = Modifier.alpha(cursorAlpha)
          )
        }
      }
    }
  }
}
