package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ConsoleLogEntity
import com.example.data.db.SubGeneratorEntity
import com.example.ui.components.GeneratorCoreCard
import com.example.ui.components.SubGeneratorItem
import com.example.ui.components.SystemConsoleBox
import com.example.ui.theme.Primary67
import com.example.ui.theme.SecondaryText

@Composable
fun DevelopScreen(
  stage: Int,
  activeNodesCount: Int,
  subGenerators: List<SubGeneratorEntity>,
  consoleLogs: List<ConsoleLogEntity>,
  onGenerateSubGenerator: () -> Unit,
  onEvolveSubGenerator: (SubGeneratorEntity) -> Unit,
  onDeleteSubGenerator: (Long) -> Unit,
  onClearConsole: () -> Unit,
  onDiagnosticPing: () -> Unit,
  modifier: Modifier = Modifier
) {
  Column(
    modifier = modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    GeneratorCoreCard(
      stage = stage,
      activeNodesCount = activeNodesCount,
      onGenerateClick = onGenerateSubGenerator
    )

    Column(
      modifier = Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Recursive Sub-Generators",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = SecondaryText
        )
        Text(
          text = "${subGenerators.size} ACTIVE LAYERS",
          fontSize = 11.sp,
          fontWeight = FontWeight.Bold,
          color = Primary67
        )
      }

      LazyColumn(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(subGenerators, key = { it.id }) { subGen ->
          SubGeneratorItem(
            subGen = subGen,
            onEvolveClick = { onEvolveSubGenerator(subGen) },
            onDeleteClick = { onDeleteSubGenerator(subGen.id) }
          )
        }
      }
    }

    SystemConsoleBox(
      logs = consoleLogs,
      onClearLogs = onClearConsole,
      onDiagnosticPing = onDiagnosticPing
    )
  }
}
