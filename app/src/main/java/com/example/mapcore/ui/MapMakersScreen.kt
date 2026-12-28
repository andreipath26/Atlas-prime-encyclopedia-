package com.example.mapcore.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mapcore.ui.theme.GlassBackground
import com.example.mapcore.ui.theme.LayerNature
import com.example.mapcore.ui.theme.LayerPlaces
import com.example.mapcore.ui.theme.LayerQuests
import kotlin.math.max

@Composable
fun MapMakersScreen() {
  var rainSolved by remember { mutableStateOf(false) }
  var bridgeSolved by remember { mutableStateOf(false) }
  var treeSolved by remember { mutableStateOf(false) }
  var animalSolved by remember { mutableStateOf(false) }
  var message by remember { mutableStateOf("The valley needs your help.") }

  val completed = listOf(rainSolved, bridgeSolved, treeSolved, animalSolved).count { it }

  fun resetValley() {
    rainSolved = false
    bridgeSolved = false
    treeSolved = false
    animalSolved = false
    message = "The valley needs your help."
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(Color(0xFF090D16))
      .padding(horizontal = 16.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    Text(
      text = "MapMakers",
      color = Color.White,
      fontSize = 28.sp,
      fontWeight = FontWeight.Bold
    )
    Text(
      text = "Saving the Valley",
      color = Color(0xFFB7C7E6),
      fontSize = 17.sp
    )

    Surface(
      modifier = Modifier.fillMaxWidth(),
      color = GlassBackground,
      shape = RoundedCornerShape(18.dp)
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = message,
          color = Color.White,
          fontSize = 15.sp,
          modifier = Modifier.weight(1f)
        )
        Text(
          text = "$completed / 4",
          color = LayerQuests,
          fontWeight = FontWeight.Bold,
          fontSize = 18.sp
        )
      }
    }

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
        .clip(RoundedCornerShape(24.dp))
    ) {
      ValleyCanvas(
        rainSolved = rainSolved,
        bridgeSolved = bridgeSolved,
        treeSolved = treeSolved,
        animalSolved = animalSolved
      )

      ValleyAction(
        label = if (rainSolved) "Rain ✓" else "Cloud",
        modifier = Modifier.align(Alignment.TopStart).padding(14.dp),
        color = LayerPlaces,
        enabled = !rainSolved
      ) {
        rainSolved = true
        message = "The river is flowing again!"
      }

      ValleyAction(
        label = if (bridgeSolved) "Bridge ✓" else "Bridge",
        modifier = Modifier.align(Alignment.CenterStart).padding(start = 14.dp),
        color = LayerQuests,
        enabled = !bridgeSolved
      ) {
        bridgeSolved = true
        message = "The farmer can reach the village."
      }

      ValleyAction(
        label = if (treeSolved) "Tree ✓" else "Plant tree",
        modifier = Modifier.align(Alignment.BottomStart).padding(14.dp),
        color = LayerNature,
        enabled = !treeSolved
      ) {
        treeSolved = true
        message = "A new home is growing for the animals."
      }

      ValleyAction(
        label = if (animalSolved) "Animal ✓" else "Help animal",
        modifier = Modifier.align(Alignment.BottomEnd).padding(14.dp),
        color = Color(0xFFF9A8D4),
        enabled = !animalSolved
      ) {
        animalSolved = true
        message = "The little fox found a safe home!"
      }

      if (completed == 4) {
        Surface(
          modifier = Modifier.align(Alignment.Center),
          color = Color(0xE61B4332),
          shape = RoundedCornerShape(20.dp)
        ) {
          Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Text("The valley is happy!", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text("You helped everyone.", color = Color(0xFFD1FAE5), fontSize = 15.sp)
          }
        }
      }
    }

    Button(
      onClick = ::resetValley,
      modifier = Modifier.fillMaxWidth().height(52.dp),
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25324A))
    ) {
      Text("Play again", fontSize = 16.sp)
    }
  }
}

@Composable
private fun ValleyAction(
  label: String,
  modifier: Modifier,
  color: Color,
  enabled: Boolean,
  onClick: () -> Unit
) {
  Button(
    onClick = onClick,
    enabled = enabled,
    modifier = modifier.height(48.dp),
    shape = RoundedCornerShape(16.dp),
    colors = ButtonDefaults.buttonColors(
      containerColor = color.copy(alpha = 0.95f),
      contentColor = Color(0xFF07111F),
      disabledContainerColor = Color(0x883A4659),
      disabledContentColor = Color(0xFFE2E8F0)
    )
  ) {
    Text(label, fontWeight = FontWeight.Bold)
  }
}

@Composable
private fun ValleyCanvas(
  rainSolved: Boolean,
  bridgeSolved: Boolean,
  treeSolved: Boolean,
  animalSolved: Boolean
) {
  Canvas(
    modifier = Modifier
      .fillMaxSize()
      .background(Color(0xFFBDE7F5))
  ) {
    val groundTop = size.height * 0.35f
    drawRect(
      color = if (rainSolved) Color(0xFF7CCB86) else Color(0xFFA8D68E),
      topLeft = Offset(0f, groundTop),
      size = size.copy(height = size.height - groundTop)
    )

    drawCircle(
      color = Color(0xFFFFD166),
      radius = size.minDimension * 0.11f,
      center = Offset(size.width * 0.82f, size.height * 0.16f)
    )

    val riverX = size.width * 0.47f
    drawLine(
      color = if (rainSolved) Color(0xFF2389C9) else Color(0xFF79C7E8),
      start = Offset(riverX, groundTop),
      end = Offset(riverX - size.width * 0.10f, size.height),
      strokeWidth = if (rainSolved) size.width * 0.12f else size.width * 0.08f,
      cap = StrokeCap.Round
    )

    drawRect(
      color = Color(0xFFD5A253),
      topLeft = Offset(size.width * 0.20f, size.height * 0.52f),
      size = size.copy(width = size.width * 0.23f, height = size.height * 0.16f)
    )

    if (bridgeSolved) {
      drawLine(
        color = Color(0xFF8A5A32),
        start = Offset(size.width * 0.34f, size.height * 0.56f),
        end = Offset(size.width * 0.59f, size.height * 0.56f),
        strokeWidth = size.width * 0.045f
      )
      drawLine(
        color = Color(0xFFE1B16A),
        start = Offset(size.width * 0.36f, size.height * 0.52f),
        end = Offset(size.width * 0.57f, size.height * 0.52f),
        strokeWidth = size.width * 0.018f
      )
    } else {
      drawLine(
        color = Color(0xFF8A5A32),
        start = Offset(size.width * 0.34f, size.height * 0.56f),
        end = Offset(size.width * 0.43f, size.height * 0.56f),
        strokeWidth = size.width * 0.045f
      )
    }

    if (treeSolved) {
      drawLine(
        color = Color(0xFF80552F),
        start = Offset(size.width * 0.72f, size.height * 0.70f),
        end = Offset(size.width * 0.72f, size.height * 0.47f),
        strokeWidth = size.width * 0.035f
      )
      drawCircle(Color(0xFF2E8B57), size.width * 0.11f, Offset(size.width * 0.68f, size.height * 0.44f))
      drawCircle(Color(0xFF3FAE63), size.width * 0.10f, Offset(size.width * 0.77f, size.height * 0.44f))
      drawCircle(Color(0xFF55C878), size.width * 0.10f, Offset(size.width * 0.72f, size.height * 0.36f))
    } else {
      drawCircle(Color(0xFF9B7653), size.width * 0.045f, Offset(size.width * 0.72f, size.height * 0.70f))
    }

    val foxColor = if (animalSolved) Color(0xFFE8793D) else Color(0xFFB45309)
    drawCircle(foxColor, size.width * 0.045f, Offset(size.width * 0.82f, size.height * 0.72f))
    drawCircle(foxColor, size.width * 0.020f, Offset(size.width * 0.79f, size.height * 0.69f))
    drawCircle(foxColor, size.width * 0.020f, Offset(size.width * 0.85f, size.height * 0.69f))

    if (!rainSolved) {
      drawCircle(Color(0xFFD7EEF7), size.width * 0.08f, Offset(size.width * 0.22f, size.height * 0.18f))
      drawCircle(Color(0xFFD7EEF7), size.width * 0.07f, Offset(size.width * 0.31f, size.height * 0.18f))
    }
  }
}
