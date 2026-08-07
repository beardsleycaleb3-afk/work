package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.OnPrimaryContainer
import com.example.ui.theme.Primary67
import com.example.ui.theme.PrimaryContainer

@Composable
fun HeaderBar(
  stage: Int,
  activeProjectName: String? = null,
  modifier: Modifier = Modifier
) {
  Row(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 12.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Column {
      Text(
        text = if (activeProjectName != null) "ACTIVE: ${activeProjectName.uppercase()}" else "META-DEV SYSTEM",
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.2.sp,
        color = Primary67
      )
      Text(
        text = "Engine Generator",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = OnPrimaryContainer
      )
    }

    Row(
      modifier = Modifier
        .background(
          color = PrimaryContainer,
          shape = RoundedCornerShape(16.dp)
        )
        .padding(horizontal = 14.dp, vertical = 8.dp)
        .testTag("stage_indicator"),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      Text(
        text = "STAGE",
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        color = OnPrimaryContainer.copy(alpha = 0.6f)
      )
      Text(
        text = String.format("%02d", stage),
        fontSize = 18.sp,
        fontWeight = FontWeight.ExtraBold,
        color = OnPrimaryContainer
      )
    }
  }
}
