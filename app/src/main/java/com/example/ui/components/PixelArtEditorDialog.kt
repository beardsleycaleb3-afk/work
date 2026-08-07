package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MonospaceFontFamily
import com.example.ui.theme.Primary67

private const val GRID_SIZE = 16

val DefaultPalette = listOf(
  Color(0xFF39FF14), // Neon Green
  Color(0xFF00F0FF), // Cyber Cyan
  Color(0xFFA855F7), // Vivid Purple
  Color(0xFFEC4899), // Neon Pink
  Color(0xFFFACC15), // Solar Yellow
  Color(0xFFEF4444), // Signal Red
  Color(0xFF1E293B), // Dark Slate
  Color(0xFFFFFFFF), // Pure White
  Color(0xFF000000)  // Black / Eraser
)

fun loadPresetHeart(gridColors: androidx.compose.runtime.snapshots.SnapshotStateList<Color>) {
  val bg = Color(0xFF0F172A)
  val red = Color(0xFFEF4444)
  val highlight = Color(0xFFFCA5A5)
  val outline = Color(0xFF450A0A)

  val pattern = arrayOf(
    "................",
    "................",
    "..OOOO....OOOO..",
    ".ORRRRO..ORRRRO.",
    ".ORHHRRRORRRRRRO",
    ".ORHHRRRRRRRRRRO",
    ".ORRRRRRRRRRRRRO",
    "..ORRRRRRRRRRRO.",
    "..ORRRRRRRRRRRO.",
    "...ORRRRRRRRRO..",
    "....ORRRRRRRO...",
    ".....ORRRRRO....",
    "......ORRRO.....",
    ".......ORO......",
    "........O.......",
    "................"
  )

  for (r in 0 until 16) {
    for (c in 0 until 16) {
      val char = pattern[r][c]
      gridColors[r * 16 + c] = when (char) {
        'O' -> outline
        'R' -> red
        'H' -> highlight
        else -> bg
      }
    }
  }
}

fun loadPresetGrassTile(gridColors: androidx.compose.runtime.snapshots.SnapshotStateList<Color>) {
  val bg = Color(0xFF0F172A)
  val grass = Color(0xFF39FF14)
  val darkGrass = Color(0xFF15803D)
  val dirt = Color(0xFF78350F)
  val darkDirt = Color(0xFF451A03)
  val stone = Color(0xFF64748B)

  val pattern = arrayOf(
    "GGGGGGGGGGGGGGGG",
    "GGGGGGGGGGGGGGGG",
    "DDGGDDGDGGDDGDGG",
    "DDDDDDDDDDDDDDDD",
    "DDDDDDDDSDDDDDDD",
    "DDDDDDDDDDDDSDDD",
    "DDSDDDDDDDDDDDDD",
    "DDDDDDDDDDDDDDDD",
    "DDDDDDSDDDDDDDDD",
    "DDDDDDDDDDDDDDDD",
    "DDSDDDDDDDDDSDDD",
    "DDDDDDDDDDDDDDDD",
    "DDDDDDSDDDDDDDDD",
    "DDDDDDDDDDDDDDDD",
    "dddddddddddddddd",
    "dddddddddddddddd"
  )

  for (r in 0 until 16) {
    for (c in 0 until 16) {
      val char = pattern[r][c]
      gridColors[r * 16 + c] = when (char) {
        'G' -> grass
        'D' -> dirt
        'S' -> stone
        'd' -> darkDirt
        else -> bg
      }
    }
  }
}

fun loadPresetCyberCoin(gridColors: androidx.compose.runtime.snapshots.SnapshotStateList<Color>) {
  val bg = Color(0xFF0F172A)
  val gold = Color(0xFFFACC15)
  val darkGold = Color(0xFFCA8A04)
  val cyan = Color(0xFF00F0FF)
  val outline = Color(0xFF854D0E)

  val pattern = arrayOf(
    "................",
    ".....OOOOOO.....",
    "...OOGGGGGGOO...",
    "..OGGGGGGGGGGO..",
    ".OGGGGCGGGCGGGO.",
    ".OGGGCCCGCGCCGO.",
    "OGGGGGCGGGCGGGGG",
    "OGGGGGCCCCCCGGGG",
    "OGGGGGCCCCCCGGGG",
    "OGGGGGGCGGGCGGGG",
    ".OGGGCCCGCGCCGO.",
    ".OGGGGCGGGCGGGO.",
    "..OGGGGGGGGGGO..",
    "...OOGGGGGGOO...",
    ".....OOOOOO.....",
    "................"
  )

  for (r in 0 until 16) {
    for (c in 0 until 16) {
      val char = pattern[r][c]
      gridColors[r * 16 + c] = when (char) {
        'O' -> outline
        'G' -> gold
        'C' -> cyan
        else -> bg
      }
    }
  }
}

fun loadPresetHeroSprite(gridColors: androidx.compose.runtime.snapshots.SnapshotStateList<Color>) {
  val bg = Color(0xFF0F172A)
  val helm = Color(0xFF00F0FF)
  val visor = Color(0xFF39FF14)
  val armor = Color(0xFFA855F7)
  val boots = Color(0xFFE2E8F0)
  val outline = Color(0xFF020617)

  val pattern = arrayOf(
    "................",
    ".....OOOOOO.....",
    "....OHHHHHHO....",
    "....OHHHHHHO....",
    "....OHVVVVHO....",
    "....OHHHHHHO....",
    ".....OOOOOO.....",
    "....OAAAAAAO....",
    "...OAAAAAAAAO...",
    "...OAAAAAAAAO...",
    "...OAAOOOOAAO...",
    "....OO....OO....",
    "....OB....OB....",
    "....OB....OB....",
    "....OO....OO....",
    "................"
  )

  for (r in 0 until 16) {
    for (c in 0 until 16) {
      val char = pattern[r][c]
      gridColors[r * 16 + c] = when (char) {
        'O' -> outline
        'H' -> helm
        'V' -> visor
        'A' -> armor
        'B' -> boots
        else -> bg
      }
    }
  }
}

fun loadPresetManaCrystal(gridColors: androidx.compose.runtime.snapshots.SnapshotStateList<Color>) {
  val bg = Color(0xFF0F172A)
  val purple = Color(0xFFA855F7)
  val lightPurple = Color(0xFFE9D5FF)
  val darkPurple = Color(0xFF581C87)
  val glow = Color(0xFFEC4899)

  val pattern = arrayOf(
    ".......PP.......",
    "......PPPP......",
    ".....PPLPPP.....",
    "....PPLPPLPP....",
    "...PPLPPPLPPP...",
    "..PPLPPPPPLPPP..",
    ".PPLPPPPPPPLPPP.",
    "PPPPPPPPPPPPPPPP",
    ".PPPPPDDDDDPPPP.",
    "..PPPPDDDDPPPP..",
    "...PPPDDDDPPP...",
    "....PPDDDDPP....",
    ".....PPDDPP.....",
    "......PPDDP.....",
    ".......PP.......",
    "................"
  )

  for (r in 0 until 16) {
    for (c in 0 until 16) {
      val char = pattern[r][c]
      gridColors[r * 16 + c] = when (char) {
        'P' -> purple
        'L' -> lightPurple
        'D' -> darkPurple
        'G' -> glow
        else -> bg
      }
    }
  }
}

fun proceduralGenerate(
  gridColors: androidx.compose.runtime.snapshots.SnapshotStateList<Color>,
  category: String
): String {
  val rand = java.util.Random()
  val bg = Color(0xFF0F172A)

  when (category) {
    "Tile" -> {
      val topColor = listOf(Color(0xFF39FF14), Color(0xFF00F0FF), Color(0xFFFACC15)).random()
      val bodyColor = listOf(Color(0xFF78350F), Color(0xFF334155), Color(0xFF581C87)).random()
      val accent = listOf(Color(0xFF64748B), Color(0xFFE2E8F0), Color(0xFF020617)).random()

      for (r in 0 until 16) {
        for (c in 0 until 16) {
          val idx = r * 16 + c
          gridColors[idx] = when {
            r < 3 -> topColor
            r == 3 -> if (rand.nextBoolean()) topColor else bodyColor
            else -> if (rand.nextFloat() > 0.85f) accent else bodyColor
          }
        }
      }
      return "Proc_Tile_" + (10..99).random()
    }
    "Item" -> {
      val primary = listOf(Color(0xFFFACC15), Color(0xFFEC4899), Color(0xFF00F0FF)).random()
      val secondary = Color(0xFFFFFFFF)

      for (r in 0 until 16) {
        for (c in 0 until 16) {
          val distFromCenter = Math.hypot((r - 7.5), (c - 7.5))
          val idx = r * 16 + c
          gridColors[idx] = when {
            distFromCenter <= 4.5 -> primary
            distFromCenter <= 5.5 -> secondary
            else -> bg
          }
        }
      }
      return "Proc_Item_" + (10..99).random()
    }
    "Character" -> {
      loadPresetHeroSprite(gridColors)
      // apply random color swap to armor and helm
      val newHelm = listOf(Color(0xFF00F0FF), Color(0xFFFACC15), Color(0xFF39FF14)).random()
      val newArmor = listOf(Color(0xFFEC4899), Color(0xFFA855F7), Color(0xFFEF4444)).random()
      for (i in 0 until gridColors.size) {
        if (gridColors[i] == Color(0xFF00F0FF)) gridColors[i] = newHelm
        else if (gridColors[i] == Color(0xFFA855F7)) gridColors[i] = newArmor
      }
      return "Proc_Hero_" + (10..99).random()
    }
    else -> {
      loadPresetGrassTile(gridColors)
      return "Proc_Asset_" + (10..99).random()
    }
  }
}

@Composable
fun PixelArtEditorDialog(
  onDismiss: () -> Unit,
  onSavePixelArt: (name: String, type: String, version: String, pixelData: String) -> Unit
) {
  var assetName by remember { mutableStateOf("Pixel_Sprite_01") }
  var assetType by remember { mutableStateOf("2D Pixel Art") }
  var assetVersion by remember { mutableStateOf("v1.0") }
  var selectedColor by remember { mutableStateOf(DefaultPalette[0]) }
  var showPreviewModal by remember { mutableStateOf(false) }
  var activeTemplateDesc by remember { mutableStateOf("Custom 16x16 Pixel Grid Canvas for OS Engine") }

  // Color Selector Customizer states ("Color selector has a color selector")
  var showCustomColorPicker by remember { mutableStateOf(false) }
  var redVal by remember { mutableFloatStateOf(selectedColor.red * 255f) }
  var greenVal by remember { mutableFloatStateOf(selectedColor.green * 255f) }
  var blueVal by remember { mutableFloatStateOf(selectedColor.blue * 255f) }
  val customSwatches = remember { mutableStateListOf<Color>() }

  // Multi-frame animation & Onion Skin states
  var showOnionSkin by remember { mutableStateOf(true) }
  var currentFrameIndex by remember { mutableIntStateOf(0) }
  val animationFrames = remember {
    mutableStateListOf<List<Color>>(
      List(GRID_SIZE * GRID_SIZE) { Color(0xFF0F172A) }
    )
  }

  // 16x16 grid initialized with dark transparent slate
  val gridColors = remember {
    mutableStateListOf<Color>().apply {
      repeat(GRID_SIZE * GRID_SIZE) {
        add(Color(0xFF0F172A))
      }
    }
  }

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(24.dp),
    containerColor = Color(0xFF0A0A0C),
    titleContentColor = Color.White,
    textContentColor = Color.White,
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "2D PIXEL ART EDITOR",
            fontFamily = MonospaceFontFamily,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF39FF14)
          )
          Text(
            text = "Full In-Depth Touch Asset Synthesizer Engine",
            fontSize = 11.sp,
            color = Color.Gray
          )
        }

        Box(
          modifier = Modifier
            .size(36.dp)
            .background(Color(0xFF39FF14).copy(alpha = 0.2f), CircleShape),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.AutoFixHigh,
            contentDescription = null,
            tint = Color(0xFF39FF14),
            modifier = Modifier.size(20.dp)
          )
        }
      }
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Pixel Canvas
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(RoundedCornerShape(12.dp))
            .border(2.dp, Color(0xFF39FF14), RoundedCornerShape(12.dp))
            .background(Color(0xFF020617))
        ) {
          Canvas(
            modifier = Modifier
              .fillMaxWidth()
              .aspectRatio(1f)
              .testTag("pixel_art_canvas")
              .pointerInput(selectedColor, currentFrameIndex) {
                fun paintAt(offset: Offset) {
                  val cellWidth = size.width / GRID_SIZE
                  val cellHeight = size.height / GRID_SIZE
                  val col = (offset.x / cellWidth).toInt().coerceIn(0, GRID_SIZE - 1)
                  val row = (offset.y / cellHeight).toInt().coerceIn(0, GRID_SIZE - 1)
                  val index = row * GRID_SIZE + col
                  gridColors[index] = selectedColor
                  if (currentFrameIndex < animationFrames.size) {
                    animationFrames[currentFrameIndex] = gridColors.toList()
                  }
                }

                detectTapGestures { offset ->
                  paintAt(offset)
                }
              }
              .pointerInput(selectedColor, currentFrameIndex) {
                fun paintAt(offset: Offset) {
                  val cellWidth = size.width / GRID_SIZE
                  val cellHeight = size.height / GRID_SIZE
                  val col = (offset.x / cellWidth).toInt().coerceIn(0, GRID_SIZE - 1)
                  val row = (offset.y / cellHeight).toInt().coerceIn(0, GRID_SIZE - 1)
                  val index = row * GRID_SIZE + col
                  gridColors[index] = selectedColor
                  if (currentFrameIndex < animationFrames.size) {
                    animationFrames[currentFrameIndex] = gridColors.toList()
                  }
                }

                detectDragGestures { change, _ ->
                  change.consume()
                  paintAt(change.position)
                }
              }
          ) {
            val cellWidth = size.width / GRID_SIZE
            val cellHeight = size.height / GRID_SIZE

            // 1. Draw Active Frame Grid Colors
            for (row in 0 until GRID_SIZE) {
              for (col in 0 until GRID_SIZE) {
                val idx = row * GRID_SIZE + col
                val color = gridColors[idx]
                drawRect(
                  color = color,
                  topLeft = Offset(col * cellWidth, row * cellHeight),
                  size = Size(cellWidth - 1f, cellHeight - 1f)
                )
              }
            }

            // 2. Draw Onion Skin Faint Outline / Ghost Layer from Previous Frame
            val previousFrameColors = if (currentFrameIndex > 0) {
              animationFrames.getOrNull(currentFrameIndex - 1)
            } else if (animationFrames.size > 1) {
              animationFrames.lastOrNull()
            } else null

            if (showOnionSkin && previousFrameColors != null) {
              for (row in 0 until GRID_SIZE) {
                for (col in 0 until GRID_SIZE) {
                  val idx = row * GRID_SIZE + col
                  val prevColor = previousFrameColors[idx]
                  if (prevColor != Color(0xFF0F172A)) {
                    // Draw faint 35% opacity ghost block
                    drawRect(
                      color = prevColor.copy(alpha = 0.35f),
                      topLeft = Offset(col * cellWidth, row * cellHeight),
                      size = Size(cellWidth - 1f, cellHeight - 1f)
                    )
                    // Draw glowing magenta neon trace border
                    drawRect(
                      color = Color(0xFFFF00FF).copy(alpha = 0.65f),
                      topLeft = Offset(col * cellWidth, row * cellHeight),
                      size = Size(cellWidth - 1f, cellHeight - 1f),
                      style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5f)
                    )
                  }
                }
              }
            }
          }
        }

        // --- MULTI-FRAME ANIMATION & ONION SKIN CONTROLS ---
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0F172A), RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFFFF00FF).copy(alpha = 0.4f), RoundedCornerShape(12.dp))
            .padding(10.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "ANIMATION FRAMES & ONION SKIN",
              fontFamily = MonospaceFontFamily,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFFFF00FF)
            )

            Button(
              onClick = { showOnionSkin = !showOnionSkin },
              shape = RoundedCornerShape(8.dp),
              colors = ButtonDefaults.buttonColors(
                containerColor = if (showOnionSkin) Color(0xFFFF00FF) else Color(0xFF334155),
                contentColor = if (showOnionSkin) Color.White else Color.Gray
              ),
              modifier = Modifier.height(30.dp)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Text("🧅 ONION SKIN", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text(
                  text = if (showOnionSkin) "ON" else "OFF",
                  fontSize = 9.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (showOnionSkin) Color.Yellow else Color.LightGray
                )
              }
            }
          }

          // Frame Selector Pills & Add Frame
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            itemsIndexed(animationFrames) { idx, _ ->
              val isSel = idx == currentFrameIndex
              OutlinedButton(
                onClick = {
                  // Save current grid
                  if (currentFrameIndex < animationFrames.size) {
                    animationFrames[currentFrameIndex] = gridColors.toList()
                  }
                  currentFrameIndex = idx
                  // Load selected frame
                  val target = animationFrames[idx]
                  for (i in gridColors.indices) {
                    gridColors[i] = target[i]
                  }
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                  containerColor = if (isSel) Color(0xFFFF00FF).copy(alpha = 0.25f) else Color.Transparent,
                  contentColor = if (isSel) Color(0xFFFF00FF) else Color.Gray
                ),
                modifier = Modifier.height(30.dp)
              ) {
                Text("Frame ${idx + 1}", fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }

            item {
              Button(
                onClick = {
                  // Save active frame
                  if (currentFrameIndex < animationFrames.size) {
                    animationFrames[currentFrameIndex] = gridColors.toList()
                  }
                  // Duplicate active frame to new frame for keyframe animation continuity
                  val newFrame = gridColors.toList()
                  animationFrames.add(newFrame)
                  currentFrameIndex = animationFrames.size - 1
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                  containerColor = Color(0xFF00F0FF),
                  contentColor = Color(0xFF0A0A0C)
                ),
                modifier = Modifier.height(30.dp)
              ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Frame", modifier = Modifier.size(12.dp))
                Text(" + FRAME", fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
          }

          Text(
            text = if (showOnionSkin) {
              if (currentFrameIndex > 0) "🧅 Onion Skin Active: Displaying 35% faint ghost outline of Frame ${currentFrameIndex} for animation tracing."
              else "🧅 Onion Skin Active: Add a 2nd frame (+ FRAME) to trace over Frame 1."
            } else {
              "🧅 Onion Skin Off: Tap 'ONION SKIN' toggle to show faint ghost trace outline of previous frame."
            },
            fontSize = 9.sp,
            color = Color.LightGray
          )
        }

        // --- ACTIVE ASSET DESCRIPTION CARD ---
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1E293B).copy(alpha = 0.6f), RoundedCornerShape(10.dp))
            .border(1.dp, Color(0xFF00F0FF).copy(alpha = 0.3f), RoundedCornerShape(10.dp))
            .padding(10.dp)
        ) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Top
          ) {
            Icon(
              imageVector = Icons.Default.Info,
              contentDescription = "Info",
              tint = Color(0xFF00F0FF),
              modifier = Modifier.size(16.dp).padding(top = 2.dp)
            )
            Column {
              Text(
                text = "IN-DEPTH ASSET SPECIFICATION:",
                fontFamily = MonospaceFontFamily,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00F0FF)
              )
              Text(
                text = activeTemplateDesc,
                fontSize = 11.sp,
                color = Color.LightGray,
                lineHeight = 15.sp
              )
            }
          }
        }

        // --- EMBEDDED PIXEL PRESETS ---
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "EMBEDDED PRESET TEMPLATES",
            fontFamily = MonospaceFontFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF00F0FF)
          )

          LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
              OutlinedButton(
                onClick = {
                  loadPresetGrassTile(gridColors)
                  assetName = "Grass_Platform_Tile"
                  activeTemplateDesc = "🌱 Grass Block: 16x16 ground tilemap asset with top-soil vegetation, dithered root lines, and dark subterranean rock matrix."
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(32.dp)
              ) {
                Text("🌱 Grass Block", fontSize = 10.sp, color = Color.White)
              }
            }
            item {
              OutlinedButton(
                onClick = {
                  loadPresetCyberCoin(gridColors)
                  assetName = "Cyber_Token_Coin"
                  activeTemplateDesc = "🪙 Cyber Coin: Animated pickup token featuring a gold outer rim and glowing 0xFF00F0FF cyan energy core."
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(32.dp)
              ) {
                Text("🪙 Cyber Coin", fontSize = 10.sp, color = Color.White)
              }
            }
            item {
              OutlinedButton(
                onClick = {
                  loadPresetHeart(gridColors)
                  assetName = "Health_Pixel_Heart"
                  activeTemplateDesc = "❤️ Pixel Heart: Consumable UI HUD recovery item with 2px dark maroon outline and soft pink specular highlight."
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(32.dp)
              ) {
                Text("❤️ Heart Item", fontSize = 10.sp, color = Color.White)
              }
            }
            item {
              OutlinedButton(
                onClick = {
                  loadPresetHeroSprite(gridColors)
                  assetName = "Hero_Cyber_Sprite"
                  activeTemplateDesc = "🦸 Hero Sprite: Animated 2D player entity with neon visor, violet power armor plates, and reinforced boots."
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(32.dp)
              ) {
                Text("🦸 Hero Sprite", fontSize = 10.sp, color = Color.White)
              }
            }
            item {
              OutlinedButton(
                onClick = {
                  loadPresetManaCrystal(gridColors)
                  assetName = "Mana_Crystal_Gem"
                  activeTemplateDesc = "💎 Mana Crystal: Magic energy item with purple crystal facets, dark shadow core, and bright specular highlights."
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(32.dp)
              ) {
                Text("💎 Mana Crystal", fontSize = 10.sp, color = Color.White)
              }
            }
          }
        }

        // --- PROCEDURAL GENERATOR ---
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "AUTO-GENERATE EXPANDED PARTS",
            fontFamily = MonospaceFontFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF39FF14)
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Button(
              onClick = {
                val newName = proceduralGenerate(gridColors, "Tile")
                assetName = newName
                activeTemplateDesc = "⚡ Auto Tile Generator: Synthesizes ground & platform textures using randomized layer noise and dithered sub-strata."
              },
              shape = RoundedCornerShape(8.dp),
              colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E293B), contentColor = Color(0xFF39FF14)),
              modifier = Modifier.weight(1f).height(34.dp)
            ) {
              Text("⚡ Auto Tile", fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }

            Button(
              onClick = {
                val newName = proceduralGenerate(gridColors, "Item")
                assetName = newName
                activeTemplateDesc = "⚡ Auto Item Generator: Computes radial distance matrices to build glowing circular pickup tokens & badges."
              },
              shape = RoundedCornerShape(8.dp),
              colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E293B), contentColor = Color(0xFF00F0FF)),
              modifier = Modifier.weight(1f).height(34.dp)
            ) {
              Text("⚡ Auto Item", fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }

            Button(
              onClick = {
                val newName = proceduralGenerate(gridColors, "Character")
                assetName = newName
                activeTemplateDesc = "⚡ Auto Hero Generator: Procedurally builds 2D cyber characters with randomized armor, helmet, and visor hues."
              },
              shape = RoundedCornerShape(8.dp),
              colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E293B), contentColor = Color(0xFFA855F7)),
              modifier = Modifier.weight(1f).height(34.dp)
            ) {
              Text("⚡ Auto Hero", fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
          }
        }

        // --- COLOR SELECTOR HAS A COLOR SELECTOR (PALETTE + ADVANCED RGB PICKER) ---
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "COLOR PALETTE & CUSTOM PICKER",
              fontFamily = MonospaceFontFamily,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF39FF14)
            )

            TextButton(
              onClick = { showCustomColorPicker = !showCustomColorPicker },
              modifier = Modifier.height(28.dp)
            ) {
              Icon(
                imageVector = Icons.Default.ColorLens,
                contentDescription = null,
                tint = Color(0xFF00F0FF),
                modifier = Modifier.size(14.dp)
              )
              Text(
                text = if (showCustomColorPicker) " Hide Picker" else " Custom Touch Picker",
                fontSize = 10.sp,
                color = Color(0xFF00F0FF)
              )
            }
          }

          // Preset Swatches Row
          LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(DefaultPalette + customSwatches) { color ->
              val isSelected = selectedColor == color
              Box(
                modifier = Modifier
                  .size(34.dp)
                  .clip(CircleShape)
                  .background(color)
                  .border(
                    width = if (isSelected) 3.dp else 1.dp,
                    color = if (isSelected) Color.White else Color.Gray,
                    shape = CircleShape
                  )
                  .clickable {
                    selectedColor = color
                    redVal = color.red * 255f
                    greenVal = color.green * 255f
                    blueVal = color.blue * 255f
                  }
              )
            }
          }

          // Custom Color Picker Drawer ("Color selector has a color selector")
          if (showCustomColorPicker) {
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0F172A), RoundedCornerShape(12.dp))
                .border(1.dp, Color(0xFF39FF14), RoundedCornerShape(12.dp))
                .padding(12.dp)
            ) {
              Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Box(
                      modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(selectedColor)
                        .border(1.dp, Color.White, CircleShape)
                    )
                    val hexStr = String.format("#%02X%02X%02X", redVal.toInt(), greenVal.toInt(), blueVal.toInt())
                    Text(
                      text = "CUSTOM COLOR: $hexStr",
                      fontFamily = MonospaceFontFamily,
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color.White
                    )
                  }

                  Button(
                    onClick = {
                      val newCustom = Color(redVal.toInt(), greenVal.toInt(), blueVal.toInt())
                      if (!customSwatches.contains(newCustom)) {
                        customSwatches.add(newCustom)
                      }
                      selectedColor = newCustom
                    },
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF39FF14), contentColor = Color(0xFF0A0A0C)),
                    modifier = Modifier.height(28.dp)
                  ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(12.dp))
                    Text(" ADD TO SWATCHES", fontSize = 9.sp, fontWeight = FontWeight.Bold)
                  }
                }

                // RED SLIDER
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Text("R: ${redVal.toInt()}", fontFamily = MonospaceFontFamily, fontSize = 10.sp, color = Color(0xFFEF4444), modifier = Modifier.widthIn(min = 40.dp))
                  Slider(
                    value = redVal,
                    onValueChange = {
                      redVal = it
                      selectedColor = Color(redVal.toInt(), greenVal.toInt(), blueVal.toInt())
                    },
                    valueRange = 0f..255f,
                    colors = SliderDefaults.colors(thumbColor = Color(0xFFEF4444), activeTrackColor = Color(0xFFEF4444)),
                    modifier = Modifier.weight(1f)
                  )
                }

                // GREEN SLIDER
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Text("G: ${greenVal.toInt()}", fontFamily = MonospaceFontFamily, fontSize = 10.sp, color = Color(0xFF39FF14), modifier = Modifier.widthIn(min = 40.dp))
                  Slider(
                    value = greenVal,
                    onValueChange = {
                      greenVal = it
                      selectedColor = Color(redVal.toInt(), greenVal.toInt(), blueVal.toInt())
                    },
                    valueRange = 0f..255f,
                    colors = SliderDefaults.colors(thumbColor = Color(0xFF39FF14), activeTrackColor = Color(0xFF39FF14)),
                    modifier = Modifier.weight(1f)
                  )
                }

                // BLUE SLIDER
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Text("B: ${blueVal.toInt()}", fontFamily = MonospaceFontFamily, fontSize = 10.sp, color = Color(0xFF00F0FF), modifier = Modifier.widthIn(min = 40.dp))
                  Slider(
                    value = blueVal,
                    onValueChange = {
                      blueVal = it
                      selectedColor = Color(redVal.toInt(), greenVal.toInt(), blueVal.toInt())
                    },
                    valueRange = 0f..255f,
                    colors = SliderDefaults.colors(thumbColor = Color(0xFF00F0FF), activeTrackColor = Color(0xFF00F0FF)),
                    modifier = Modifier.weight(1f)
                  )
                }

                // COLOR SPECIFICATION DESCRIPTION
                val hexCode = String.format("#%02X%02X%02X", redVal.toInt(), greenVal.toInt(), blueVal.toInt())
                Text(
                  text = "Color Spec: $hexCode | RGB(${redVal.toInt()}, ${greenVal.toInt()}, ${blueVal.toInt()}) | Touch Canvas Drawing Brush",
                  fontSize = 10.sp,
                  color = Color.Gray
                )
              }
            }
          }
        }

        // Action controls
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            OutlinedButton(
              onClick = {
                // Fill canvas with selected color
                for (i in 0 until gridColors.size) {
                  gridColors[i] = selectedColor
                }
              },
              shape = RoundedCornerShape(10.dp)
            ) {
              Icon(
                imageVector = Icons.Default.FormatPaint,
                contentDescription = "Fill",
                tint = Color.White,
                modifier = Modifier.size(14.dp)
              )
              Text(" Fill", fontSize = 11.sp, color = Color.White)
            }

            OutlinedButton(
              onClick = {
                // Clear canvas
                for (i in 0 until gridColors.size) {
                  gridColors[i] = Color(0xFF0F172A)
                }
              },
              shape = RoundedCornerShape(10.dp)
            ) {
              Icon(
                imageVector = Icons.Default.CleaningServices,
                contentDescription = "Clear",
                tint = Color(0xFFF2B8B5),
                modifier = Modifier.size(14.dp)
              )
              Text(" Clear", fontSize = 11.sp, color = Color(0xFFF2B8B5))
            }
          }

          Button(
            onClick = { showPreviewModal = true },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00F0FF), contentColor = Color(0xFF0A0A0C)),
            modifier = Modifier.testTag("preview_pixel_art_btn")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Visibility,
                contentDescription = "Preview",
                modifier = Modifier.size(14.dp)
              )
              Text("PREVIEW", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
          }
        }

        // Asset details input with in-depth descriptions ("every description has a description")
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          OutlinedTextField(
            value = assetName,
            onValueChange = { assetName = it },
            label = { Text("Asset Identifier Name", color = Color.LightGray) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
          )
          Text(
            text = "Description: Unique registry identifier compiled into OS_RESOURCES database pipeline.",
            fontSize = 9.sp,
            color = Color.Gray,
            modifier = Modifier.padding(start = 4.dp)
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Column(modifier = Modifier.weight(1f)) {
              OutlinedTextField(
                value = assetType,
                onValueChange = { assetType = it },
                label = { Text("Asset Type", color = Color.LightGray) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
              )
              Text(
                text = "Type: Engine graphics target.",
                fontSize = 9.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
              )
            }

            Column(modifier = Modifier.weight(1f)) {
              OutlinedTextField(
                value = assetVersion,
                onValueChange = { assetVersion = it },
                label = { Text("Version Tag", color = Color.LightGray) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
              )
              Text(
                text = "Version: Build release tag.",
                fontSize = 9.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
              )
            }
          }
        }
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (assetName.isNotBlank()) {
            val pixelDataString = gridColors.joinToString(",") { color ->
              val argb = color.value.toLong()
              String.format("#%08X", argb)
            }
            onSavePixelArt(assetName.trim(), assetType, assetVersion, pixelDataString)
            onDismiss()
          }
        },
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Primary67),
        modifier = Modifier.testTag("save_pixel_art_btn")
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          Icon(imageVector = Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
          Text("COMPILE TO OS_RESOURCES")
        }
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Cancel", color = Color.Gray)
      }
    }
  )

  if (showPreviewModal) {
    PixelArtPreviewDialog(
      gridColors = gridColors,
      assetName = assetName,
      onDismiss = { showPreviewModal = false }
    )
  }
}

@Composable
fun PixelArtPreviewDialog(
  gridColors: List<Color>,
  assetName: String,
  onDismiss: () -> Unit
) {
  var selectedTab by remember { mutableIntStateOf(0) } // 0: Scaled View, 1: Tiled Environment
  var scaleFactor by remember { mutableFloatStateOf(4f) } // 1x, 2x, 4x, 8x
  var envTheme by remember { mutableIntStateOf(0) } // 0: Cyberpunk, 1: Deep Space, 2: Matrix Green, 3: Retro Gray
  var showGridLines by remember { mutableStateOf(false) }

  val envBackgrounds = listOf(
    Color(0xFF0F172A), // Cyberpunk
    Color(0xFF020617), // Deep Space
    Color(0xFF052E16), // Matrix Green
    Color(0xFF18181B)  // Retro Gray
  )

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(24.dp),
    containerColor = Color(0xFF0A0A0C),
    titleContentColor = Color.White,
    textContentColor = Color.White,
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "ASSET GAME PREVIEW",
            fontFamily = MonospaceFontFamily,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF00F0FF)
          )
          Text(
            text = "'$assetName' in game runtime engine",
            fontSize = 11.sp,
            color = Color.Gray
          )
        }

        IconButton(onClick = onDismiss) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close preview",
            tint = Color.Gray
          )
        }
      }
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Tab selector for view modes
        TabRow(
          selectedTabIndex = selectedTab,
          containerColor = Color(0xFF1E293B),
          contentColor = Color(0xFF00F0FF),
          indicator = { tabPositions ->
            if (selectedTab < tabPositions.size) {
              TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                color = Color(0xFF00F0FF)
              )
            }
          }
        ) {
          Tab(
            selected = selectedTab == 0,
            onClick = { selectedTab = 0 },
            text = {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.ZoomIn,
                  contentDescription = null,
                  modifier = Modifier.size(12.dp)
                )
                Text("SPRITE", fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
          )
          Tab(
            selected = selectedTab == 1,
            onClick = { selectedTab = 1 },
            text = {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.GridView,
                  contentDescription = null,
                  modifier = Modifier.size(12.dp)
                )
                Text("TILED", fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
          )
          Tab(
            selected = selectedTab == 2,
            onClick = { selectedTab = 2 },
            text = {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.AutoFixHigh,
                  contentDescription = null,
                  modifier = Modifier.size(12.dp)
                )
                Text("PLAYABLE LEVEL", fontSize = 10.sp, fontWeight = FontWeight.Bold)
              }
            }
          )
        }

        // Mode In-depth Description ("every description has a description")
        val modeDesc = when (selectedTab) {
          0 -> "🔍 Scaled Sprite Mode: Nearest-neighbor raster scaling preserving 16x16 pixel integrity at ${scaleFactor.toInt()}x magnification."
          1 -> "🧩 Tiled World Matrix: 4x4 matrix repeat testing edge seam continuity, tile gap alignment, and background contrast."
          else -> "🎮 World 1-1 Playable Engine: Touch-controlled game viewport featuring D-pad navigation, gravity, coin collision matrix, and score HUD."
        }

        Box(
          modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0F172A), RoundedCornerShape(8.dp))
            .border(1.dp, Color(0xFF00F0FF).copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            .padding(8.dp)
        ) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.Info,
              contentDescription = null,
              tint = Color(0xFF00F0FF),
              modifier = Modifier.size(14.dp)
            )
            Text(
              text = modeDesc,
              fontSize = 10.sp,
              color = Color.LightGray,
              lineHeight = 14.sp
            )
          }
        }

        if (selectedTab == 0) {
          // --- SCALED SPRITE VIEW ---
          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            // Scale multiplier selector
            Row(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text("SCALE:", fontFamily = MonospaceFontFamily, fontSize = 10.sp, color = Color.Gray)
              listOf(1f to "1x", 2f to "2x", 4f to "4x", 8f to "8x").forEach { (factor, label) ->
                val isSel = scaleFactor == factor
                OutlinedButton(
                  onClick = { scaleFactor = factor },
                  shape = RoundedCornerShape(8.dp),
                  colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isSel) Color(0xFF00F0FF).copy(alpha = 0.2f) else Color.Transparent,
                    contentColor = if (isSel) Color(0xFF00F0FF) else Color.Gray
                  ),
                  modifier = Modifier.height(28.dp)
                ) {
                  Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
              }
            }

            // Preview Box
            val boxSizeDp = (16 * scaleFactor * 3.5f).dp.coerceIn(120.dp, 240.dp)
            Box(
              modifier = Modifier
                .size(boxSizeDp)
                .clip(RoundedCornerShape(12.dp))
                .background(envBackgrounds[envTheme])
                .border(2.dp, Color(0xFF00F0FF), RoundedCornerShape(12.dp)),
              contentAlignment = Alignment.Center
            ) {
              Canvas(modifier = Modifier.fillMaxSize()) {
                val cellWidth = size.width / GRID_SIZE
                val cellHeight = size.height / GRID_SIZE

                for (row in 0 until GRID_SIZE) {
                  for (col in 0 until GRID_SIZE) {
                    val idx = row * GRID_SIZE + col
                    val color = gridColors.getOrElse(idx) { Color.Transparent }
                    drawRect(
                      color = color,
                      topLeft = Offset(col * cellWidth, row * cellHeight),
                      size = Size(cellWidth, cellHeight)
                    )
                  }
                }
              }
            }

            Text(
              text = "Render size: ${ (16 * scaleFactor).toInt() }x${ (16 * scaleFactor).toInt() } px",
              fontFamily = MonospaceFontFamily,
              fontSize = 11.sp,
              color = Color.LightGray
            )
          }
        } else if (selectedTab == 1) {
          // --- TILED GAME ENVIRONMENT VIEW ---
          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            // Environment background theme selector
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text("ENV THEME:", fontFamily = MonospaceFontFamily, fontSize = 10.sp, color = Color.Gray)
              Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Cyber", "Space", "Matrix", "Slate").forEachIndexed { idx, themeName ->
                  val isSel = envTheme == idx
                  OutlinedButton(
                    onClick = { envTheme = idx },
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                      containerColor = if (isSel) Color(0xFF00F0FF).copy(alpha = 0.2f) else Color.Transparent,
                      contentColor = if (isSel) Color(0xFF00F0FF) else Color.Gray
                    ),
                    modifier = Modifier.height(26.dp)
                  ) {
                    Text(themeName, fontSize = 9.sp)
                  }
                }
              }
            }

            // Tiled Grid Display (4x4 tiles of 16x16 pixels = 64x64 total pixel matrix)
            val tilesPerRow = 4
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(envBackgrounds[envTheme])
                .border(2.dp, Color(0xFF39FF14), RoundedCornerShape(12.dp))
            ) {
              Canvas(modifier = Modifier.fillMaxSize()) {
                val tileSizeWidth = size.width / tilesPerRow
                val tileSizeHeight = size.height / tilesPerRow
                val pixelWidth = tileSizeWidth / GRID_SIZE
                val pixelHeight = tileSizeHeight / GRID_SIZE

                for (tr in 0 until tilesPerRow) {
                  for (tc in 0 until tilesPerRow) {
                    val tileOriginX = tc * tileSizeWidth
                    val tileOriginY = tr * tileSizeHeight

                    for (row in 0 until GRID_SIZE) {
                      for (col in 0 until GRID_SIZE) {
                        val idx = row * GRID_SIZE + col
                        val color = gridColors.getOrElse(idx) { Color.Transparent }
                        drawRect(
                          color = color,
                          topLeft = Offset(
                            tileOriginX + col * pixelWidth,
                            tileOriginY + row * pixelHeight
                          ),
                          size = Size(pixelWidth, pixelHeight)
                        )
                      }
                    }

                    if (showGridLines) {
                      drawRect(
                        color = Color.White.copy(alpha = 0.2f),
                        topLeft = Offset(tileOriginX, tileOriginY),
                        size = Size(tileSizeWidth, tileSizeHeight),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1f)
                      )
                    }
                  }
                }
              }

              // Game HUD overlay badge
              Box(
                modifier = Modifier
                  .align(Alignment.BottomStart)
                  .padding(8.dp)
                  .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(6.dp))
                  .padding(horizontal = 8.dp, vertical = 4.dp)
              ) {
                Text(
                  text = "GAME ENGINE WORLD RUNTIME: 4x4 TILE REPEAT",
                  fontFamily = MonospaceFontFamily,
                  fontSize = 8.sp,
                  color = Color(0xFF39FF14)
                )
              }
            }

            // Tile grid toggle
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Show Tile Boundaries",
                fontSize = 11.sp,
                color = Color.LightGray
              )
              TextButton(onClick = { showGridLines = !showGridLines }) {
                Text(
                  text = if (showGridLines) "Hide Grid" else "Show Grid",
                  fontSize = 10.sp,
                  color = Color(0xFF00F0FF)
                )
              }
            }
          }
        } else {
          // --- PLAYABLE LEVEL PREVIEW (TAB 2) ---
          var playerX by remember { mutableIntStateOf(1) }
          var playerY by remember { mutableIntStateOf(5) }
          var coinsCollected by remember { mutableIntStateOf(0) }
          var isJumping by remember { mutableStateOf(false) }

          // 8x8 level matrix: 1 = platform tile (uses custom pixel art), 0 = air, 2 = collectible
          val levelMap = remember {
            arrayOf(
              intArrayOf(0, 0, 0, 0, 0, 0, 0, 0),
              intArrayOf(0, 0, 0, 2, 0, 0, 2, 0),
              intArrayOf(0, 0, 1, 1, 1, 0, 1, 1),
              intArrayOf(0, 0, 0, 0, 0, 0, 0, 0),
              intArrayOf(0, 2, 0, 0, 0, 2, 0, 0),
              intArrayOf(1, 1, 0, 0, 1, 1, 1, 0),
              intArrayOf(1, 1, 1, 1, 1, 1, 1, 1),
              intArrayOf(1, 1, 1, 1, 1, 1, 1, 1)
            )
          }

          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            // Level HUD
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "WORLD 1-1 ENGINE RUNTIME",
                fontFamily = MonospaceFontFamily,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF39FF14)
              )
              Text(
                text = "SCORE: ${coinsCollected * 100} PTS",
                fontFamily = MonospaceFontFamily,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFACC15)
              )
            }

            // 8x8 Playable Level Viewport
            val gridDimensions = 8
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF020617))
                .border(2.dp, Color(0xFF00F0FF), RoundedCornerShape(12.dp))
            ) {
              Canvas(modifier = Modifier.fillMaxSize()) {
                val tileSizeWidth = size.width / gridDimensions
                val tileSizeHeight = size.height / gridDimensions
                val pixelWidth = tileSizeWidth / GRID_SIZE
                val pixelHeight = tileSizeHeight / GRID_SIZE

                // 1. Draw Level Tiles
                for (r in 0 until gridDimensions) {
                  for (c in 0 until gridDimensions) {
                    val tileType = levelMap[r][c]
                    val originX = c * tileSizeWidth
                    val originY = r * tileSizeHeight

                    if (tileType == 1) {
                      // Draw user's custom 16x16 pixel art tile
                      for (row in 0 until GRID_SIZE) {
                        for (col in 0 until GRID_SIZE) {
                          val idx = row * GRID_SIZE + col
                          val color = gridColors.getOrElse(idx) { Color.Transparent }
                          drawRect(
                            color = color,
                            topLeft = Offset(originX + col * pixelWidth, originY + row * pixelHeight),
                            size = Size(pixelWidth, pixelHeight)
                          )
                        }
                      }
                    } else if (tileType == 2) {
                      // Collectible coin/star
                      drawCircle(
                        color = Color(0xFFFACC15),
                        radius = tileSizeWidth * 0.25f,
                        center = Offset(originX + tileSizeWidth / 2, originY + tileSizeHeight / 2)
                      )
                    }
                  }
                }

                // 2. Draw Hero Player
                val px = playerX * tileSizeWidth + tileSizeWidth / 2
                val py = (if (isJumping) (playerY - 1) else playerY) * tileSizeHeight + tileSizeHeight / 2
                drawCircle(
                  color = Color(0xFF00F0FF),
                  radius = tileSizeWidth * 0.35f,
                  center = Offset(px, py)
                )
                drawCircle(
                  color = Color(0xFF39FF14),
                  radius = tileSizeWidth * 0.15f,
                  center = Offset(px, py)
                )
              }

              // Engine log status
              Box(
                modifier = Modifier
                  .align(Alignment.BottomStart)
                  .padding(8.dp)
                  .background(Color.Black.copy(alpha = 0.8f), RoundedCornerShape(6.dp))
                  .padding(horizontal = 8.dp, vertical = 4.dp)
              ) {
                Text(
                  text = "PLAYER POS: ($playerX, $playerY) | TILE: '$assetName'",
                  fontFamily = MonospaceFontFamily,
                  fontSize = 8.sp,
                  color = Color.White
                )
              }
            }

            // Interactive Player Controls
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceEvenly,
              verticalAlignment = Alignment.CenterVertically
            ) {
              OutlinedButton(
                onClick = {
                  if (playerX > 0) {
                    playerX -= 1
                    if (levelMap[playerY][playerX] == 2) {
                      levelMap[playerY][playerX] = 0
                      coinsCollected += 1
                    }
                  }
                },
                shape = RoundedCornerShape(8.dp)
              ) {
                Text("◄ LEFT", fontSize = 11.sp, color = Color.White)
              }

              Button(
                onClick = {
                  isJumping = true
                  if (playerY > 1 && levelMap[playerY - 1][playerX] == 2) {
                    levelMap[playerY - 1][playerX] = 0
                    coinsCollected += 1
                  }
                  // Reset jump after brief delay simulation
                  isJumping = false
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF39FF14), contentColor = Color(0xFF0A0A0C))
              ) {
                Text("JUMP ▲", fontSize = 11.sp, fontWeight = FontWeight.Bold)
              }

              OutlinedButton(
                onClick = {
                  if (playerX < gridDimensions - 1) {
                    playerX += 1
                    if (levelMap[playerY][playerX] == 2) {
                      levelMap[playerY][playerX] = 0
                      coinsCollected += 1
                    }
                  }
                },
                shape = RoundedCornerShape(8.dp)
              ) {
                Text("RIGHT ►", fontSize = 11.sp, color = Color.White)
              }
            }
          }
        }
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Primary67)
      ) {
        Text("CLOSE PREVIEW")
      }
    }
  )
}
