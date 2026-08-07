package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

@Composable
fun ResourcePreviewCanvas(
  resourceName: String,
  pixelData: String? = null,
  avatarTag: String = "OS",
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(12.dp))
      .background(Color(0xFF0F172A))
      .border(1.dp, Color(0xFF334155), RoundedCornerShape(12.dp))
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      when {
        !pixelData.isNullOrEmpty() -> {
          drawCustomPixelGrid(pixelData!!)
        }
        resourceName.contains("OpenGameArt", ignoreCase = true) -> {
          drawOpenGameArtTilemapPreview()
        }
        resourceName.contains("Godot", ignoreCase = true) -> {
          drawGodotEngineViewportPreview()
        }
        resourceName.contains("LibreSprite", ignoreCase = true) -> {
          drawLibreSpriteAnimationPreview()
        }
        resourceName.contains("Krita", ignoreCase = true) -> {
          drawKritaDigitalPaintPreview()
        }
        resourceName.contains("Unity", ignoreCase = true) -> {
          drawUnity3DMeshPreview()
        }
        else -> {
          drawGenericResourcePreview(avatarTag)
        }
      }
    }
  }
}

// 1. DRAW CUSTOM 16x16 PIXEL ART GRID
private fun DrawScope.drawCustomPixelGrid(pixelData: String) {
  val colors = pixelData.split(",").mapNotNull { hex ->
    try {
      Color(android.graphics.Color.parseColor(hex.trim()))
    } catch (e: Exception) {
      null
    }
  }

  val gridSize = 16
  val cellW = size.width / gridSize
  val cellH = size.height / gridSize

  for (row in 0 until gridSize) {
    for (col in 0 until gridSize) {
      val idx = row * gridSize + col
      val c = colors.getOrNull(idx) ?: Color(0xFF0F172A)
      drawRect(
        color = c,
        topLeft = Offset(col * cellW, row * cellH),
        size = Size(cellW, cellH)
      )
    }
  }
}

// 2. DRAW OPENGAMEART 2D TILEMAP & SPRITE PREVIEW
private fun DrawScope.drawOpenGameArtTilemapPreview() {
  val w = size.width
  val h = size.height
  val grid = 8
  val cw = w / grid
  val ch = h / grid

  // Background dark grid
  for (r in 0 until grid) {
    for (c in 0 until grid) {
      val isAlt = (r + c) % 2 == 0
      drawRect(
        color = if (isAlt) Color(0xFF1E293B) else Color(0xFF0F172A),
        topLeft = Offset(c * cw, r * ch),
        size = Size(cw, ch)
      )
    }
  }

  // Top Grass Tilemap (row 2 & 3)
  for (c in 0 until grid) {
    // Grass top
    drawRect(color = Color(0xFF22C55E), topLeft = Offset(c * cw, 2 * ch), size = Size(cw, ch * 0.4f))
    // Dirt body
    drawRect(color = Color(0xFF854D0E), topLeft = Offset(c * cw, 2 * ch + ch * 0.4f), size = Size(cw, ch * 0.6f))
    // Deep stone layer
    drawRect(color = Color(0xFF475569), topLeft = Offset(c * cw, 3 * ch), size = Size(cw, ch))
  }

  // Gold Coin (row 1, col 2)
  drawCircle(color = Color(0xFFEAB308), radius = cw * 0.4f, center = Offset(2.5f * cw, 1f * ch))
  drawCircle(color = Color(0xFFFEF08A), radius = cw * 0.2f, center = Offset(2.5f * cw, 1f * ch))

  // Health Heart (row 1, col 5)
  val heartPath = Path().apply {
    moveTo(5.5f * cw, 1.2f * ch)
    cubicTo(5.2f * cw, 0.7f * ch, 4.7f * cw, 0.7f * ch, 4.7f * cw, 1.1f * ch)
    cubicTo(4.7f * cw, 1.4f * ch, 5.5f * cw, 1.7f * ch, 5.5f * cw, 1.7f * ch)
    cubicTo(5.5f * cw, 1.7f * ch, 6.3f * cw, 1.4f * ch, 6.3f * cw, 1.1f * ch)
    cubicTo(6.3f * cw, 0.7f * ch, 5.8f * cw, 0.7f * ch, 5.5f * cw, 1.2f * ch)
  }
  drawPath(path = heartPath, color = Color(0xFFEF4444))

  // Character Sprite on Ground (row 4, col 3)
  drawRoundRect(
    color = Color(0xFF38BDF8),
    topLeft = Offset(3.2f * cw, 4.2f * ch),
    size = Size(cw * 1.6f, ch * 1.6f),
    cornerRadius = CornerRadius(4f, 4f)
  )
  // Neon Visor
  drawRect(
    color = Color(0xFF00F0FF),
    topLeft = Offset(3.8f * cw, 4.5f * ch),
    size = Size(cw * 0.8f, ch * 0.3f)
  )

  // Subtle Cyan Grid Overlay
  for (i in 1 until grid) {
    drawLine(Color(0xFF334155), Offset(i * cw, 0f), Offset(i * cw, h), strokeWidth = 1f)
    drawLine(Color(0xFF334155), Offset(0f, i * ch), Offset(w, i * ch), strokeWidth = 1f)
  }
}

// 3. DRAW GODOT ENGINE VIEWPORT PREVIEW
private fun DrawScope.drawGodotEngineViewportPreview() {
  val w = size.width
  val h = size.height

  // Engine Dark Canvas
  drawRect(color = Color(0xFF1E2638), topLeft = Offset.Zero, size = Size(w, h))

  // Top Bar
  drawRect(color = Color(0xFF111827), topLeft = Offset.Zero, size = Size(w, h * 0.18f))
  drawCircle(color = Color(0xFF478CBF), radius = h * 0.05f, center = Offset(w * 0.08f, h * 0.09f))
  drawRect(color = Color(0xFF478CBF), topLeft = Offset(w * 0.18f, h * 0.06f), size = Size(w * 0.5f, h * 0.06f))

  // 2D Viewport Grid Lines
  val gridStep = w / 6
  for (i in 0..6) {
    drawLine(Color(0xFF2E3A52), Offset(i * gridStep, h * 0.18f), Offset(i * gridStep, h), strokeWidth = 1f)
    drawLine(Color(0xFF2E3A52), Offset(0f, h * 0.18f + i * (h * 0.82f / 6)), Offset(w, h * 0.18f + i * (h * 0.82f / 6)), strokeWidth = 1f)
  }

  // Godot Blue Mascot Face in Center
  val cx = w * 0.5f
  val cy = h * 0.58f
  val headR = w * 0.22f

  // Robot Head
  drawRoundRect(
    color = Color(0xFF478CBF),
    topLeft = Offset(cx - headR, cy - headR),
    size = Size(headR * 2, headR * 1.8f),
    cornerRadius = CornerRadius(12f, 12f)
  )
  // Robot Ears
  drawRect(color = Color(0xFF478CBF), topLeft = Offset(cx - headR * 1.2f, cy - headR * 0.3f), size = Size(headR * 0.4f, headR * 0.6f))
  drawRect(color = Color(0xFF478CBF), topLeft = Offset(cx + headR * 0.8f, cy - headR * 0.3f), size = Size(headR * 0.4f, headR * 0.6f))

  // Robot Eyes
  drawCircle(color = Color.White, radius = headR * 0.28f, center = Offset(cx - headR * 0.45f, cy - headR * 0.2f))
  drawCircle(color = Color.White, radius = headR * 0.28f, center = Offset(cx + headR * 0.45f, cy - headR * 0.2f))
  drawCircle(color = Color(0xFF1E2638), radius = headR * 0.14f, center = Offset(cx - headR * 0.45f, cy - headR * 0.2f))
  drawCircle(color = Color(0xFF1E2638), radius = headR * 0.14f, center = Offset(cx + headR * 0.45f, cy - headR * 0.2f))

  // Camera Bounding Box
  drawRoundRect(
    color = Color(0xFF00F0FF),
    topLeft = Offset(w * 0.15f, h * 0.28f),
    size = Size(w * 0.7f, h * 0.6f),
    cornerRadius = CornerRadius(6f, 6f),
    style = Stroke(width = 2f)
  )
}

// 4. DRAW LIBRESPRITE ANIMATION PREVIEW
private fun DrawScope.drawLibreSpriteAnimationPreview() {
  val w = size.width
  val h = size.height

  // Checkerboard Canvas
  val cols = 8
  val cw = w / cols
  for (r in 0 until cols) {
    for (c in 0 until cols) {
      val isAlt = (r + c) % 2 == 0
      drawRect(
        color = if (isAlt) Color(0xFF1E293B) else Color(0xFF0F172A),
        topLeft = Offset(c * cw, r * cw),
        size = Size(cw, cw)
      )
    }
  }

  // Active Frame Sprite (Centered)
  drawRoundRect(
    color = Color(0xFF10B981),
    topLeft = Offset(w * 0.35f, h * 0.25f),
    size = Size(w * 0.32f, h * 0.4f),
    cornerRadius = CornerRadius(6f, 6f)
  )
  drawRect(color = Color(0xFF39FF14), topLeft = Offset(w * 0.4f, h * 0.32f), size = Size(w * 0.22f, h * 0.1f))

  // Onion Skin Ghost Frame (Magenta trace shifted right)
  drawRoundRect(
    color = Color(0xFFFF00FF).copy(alpha = 0.35f),
    topLeft = Offset(w * 0.48f, h * 0.25f),
    size = Size(w * 0.32f, h * 0.4f),
    cornerRadius = CornerRadius(6f, 6f)
  )
  drawRoundRect(
    color = Color(0xFFFF00FF),
    topLeft = Offset(w * 0.48f, h * 0.25f),
    size = Size(w * 0.32f, h * 0.4f),
    cornerRadius = CornerRadius(6f, 6f),
    style = Stroke(width = 1.5f)
  )

  // Bottom Timeline Track
  drawRect(color = Color(0xFF020617), topLeft = Offset(0f, h * 0.8f), size = Size(w, h * 0.2f))
  val frameW = w / 5
  for (f in 0 until 5) {
    val isCur = f == 1
    drawRoundRect(
      color = if (isCur) Color(0xFFFF00FF) else Color(0xFF334155),
      topLeft = Offset(f * frameW + 2f, h * 0.84f),
      size = Size(frameW - 4f, h * 0.12f),
      cornerRadius = CornerRadius(4f, 4f)
    )
  }
}

// 5. DRAW KRITA DIGITAL PAINT PREVIEW
private fun DrawScope.drawKritaDigitalPaintPreview() {
  val w = size.width
  val h = size.height

  // Dark Canvas Background
  drawRect(color = Color(0xFF18181B), topLeft = Offset.Zero, size = Size(w, h))

  // Painterly Brush Strokes
  val p1 = Path().apply {
    moveTo(w * 0.1f, h * 0.3f)
    cubicTo(w * 0.3f, h * 0.1f, w * 0.6f, h * 0.6f, w * 0.9f, h * 0.2f)
  }
  drawPath(path = p1, color = Color(0xFF8B5CF6), style = Stroke(width = 16f))

  val p2 = Path().apply {
    moveTo(w * 0.15f, h * 0.65f)
    cubicTo(w * 0.4f, h * 0.85f, w * 0.7f, h * 0.45f, w * 0.85f, h * 0.7f)
  }
  drawPath(path = p2, color = Color(0xFF00F0FF), style = Stroke(width = 12f))

  val p3 = Path().apply {
    moveTo(w * 0.2f, h * 0.2f)
    cubicTo(w * 0.5f, h * 0.5f, w * 0.3f, h * 0.8f, w * 0.75f, h * 0.85f)
  }
  drawPath(path = p3, color = Color(0xFFEC4899), style = Stroke(width = 8f))

  // Color Swatch Rosette in Corner
  val swR = w * 0.12f
  val swCx = w * 0.82f
  val swCy = h * 0.22f
  drawCircle(color = Color(0xFFEF4444), radius = swR, center = Offset(swCx - 8f, swCy - 8f))
  drawCircle(color = Color(0xFFEAB308), radius = swR, center = Offset(swCx + 8f, swCy - 8f))
  drawCircle(color = Color(0xFF3B82F6), radius = swR, center = Offset(swCx, swCy + 8f))
}

// 6. DRAW UNITY 3D MESH PREVIEW
private fun DrawScope.drawUnity3DMeshPreview() {
  val w = size.width
  val h = size.height

  // Dark 3D Viewport
  drawRect(color = Color(0xFF0B0F19), topLeft = Offset.Zero, size = Size(w, h))

  // Perspective 3D Grid Floor
  val cx = w * 0.5f
  val horizonY = h * 0.45f
  for (i in -4..4) {
    drawLine(
      color = Color(0xFF1E293B),
      start = Offset(cx + i * (w * 0.05f), horizonY),
      end = Offset(cx + i * (w * 0.22f), h),
      strokeWidth = 1.5f
    )
  }
  for (j in 1..4) {
    val y = horizonY + j * (h * 0.55f / 4)
    drawLine(color = Color(0xFF1E293B), start = Offset(0f, y), end = Offset(w, y), strokeWidth = 1.5f)
  }

  // 3D Gem Mesh Wireframe
  val gemPath = Path().apply {
    moveTo(cx, h * 0.15f) // Top apex
    lineTo(cx - w * 0.22f, h * 0.35f) // Left corner
    lineTo(cx + w * 0.22f, h * 0.35f) // Right corner
    close()
    moveTo(cx - w * 0.22f, h * 0.35f)
    lineTo(cx, h * 0.65f) // Bottom apex
    lineTo(cx + w * 0.22f, h * 0.35f)
  }
  drawPath(path = gemPath, color = Color(0xFF6366F1), style = Stroke(width = 2.5f))

  // Inner Facet Accent
  val innerPath = Path().apply {
    moveTo(cx, h * 0.15f)
    lineTo(cx, h * 0.65f)
  }
  drawPath(path = innerPath, color = Color(0xFF00F0FF), style = Stroke(width = 1.5f))

  // RGB Axis Tripod in Corner
  val axX = w * 0.15f
  val axY = h * 0.82f
  drawLine(color = Color(0xFFEF4444), start = Offset(axX, axY), end = Offset(axX + 24f, axY), strokeWidth = 3f) // X Axis Red
  drawLine(color = Color(0xFF22C55E), start = Offset(axX, axY), end = Offset(axX, axY - 24f), strokeWidth = 3f) // Y Axis Green
  drawLine(color = Color(0xFF3B82F6), start = Offset(axX, axY), end = Offset(axX - 14f, axY + 14f), strokeWidth = 3f) // Z Axis Blue
}

// 7. DRAW GENERIC RESOURCE PREVIEW
private fun DrawScope.drawGenericResourcePreview(avatarTag: String) {
  val w = size.width
  val h = size.height

  drawRect(color = Color(0xFF0F172A), topLeft = Offset.Zero, size = Size(w, h))

  // Circuit board traces
  drawLine(color = Color(0xFF3B82F6).copy(alpha = 0.4f), start = Offset(w * 0.1f, h * 0.2f), end = Offset(w * 0.5f, h * 0.2f), strokeWidth = 2f)
  drawLine(color = Color(0xFF3B82F6).copy(alpha = 0.4f), start = Offset(w * 0.5f, h * 0.2f), end = Offset(w * 0.5f, h * 0.8f), strokeWidth = 2f)
  drawCircle(color = Color(0xFF39FF14), radius = 6f, center = Offset(w * 0.5f, h * 0.8f))

  // Outer glowing pulse ring
  drawCircle(
    color = Color(0xFF00F0FF).copy(alpha = 0.3f),
    radius = w * 0.28f,
    center = Offset(w * 0.5f, h * 0.5f)
  )
}
