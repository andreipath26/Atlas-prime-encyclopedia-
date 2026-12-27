package com.example.mapcore.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mapcore.data.MapLayer
import com.example.mapcore.data.MapPoint
import com.example.mapcore.ui.theme.GlassBackground
import com.example.mapcore.ui.theme.LayerNature
import com.example.mapcore.ui.theme.LayerPlaces
import com.example.mapcore.ui.theme.LayerQuests
import com.example.mapcore.ui.theme.SurfaceBorder

@Composable
fun LayerBar(
  activeLayers: Set<MapLayer>,
  onLayerToggle: (MapLayer) -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    modifier = modifier.padding(top = 24.dp),
    color = GlassBackground,
    shape = RoundedCornerShape(28.dp),
    border = BorderStroke(1.dp, SurfaceBorder)
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      LayerChip("Places", MapLayer.PLACES, LayerPlaces, activeLayers, onLayerToggle)
      LayerChip("Nature", MapLayer.NATURE, LayerNature, activeLayers, onLayerToggle)
      LayerChip("Quests", MapLayer.QUESTS, LayerQuests, activeLayers, onLayerToggle)
    }
  }
}

@Composable
private fun LayerChip(
  label: String,
  layer: MapLayer,
  color: Color,
  activeLayers: Set<MapLayer>,
  onLayerToggle: (MapLayer) -> Unit
) {
  Text(
    text = label,
    color = if (layer in activeLayers) color else Color.Gray,
    fontSize = 12.sp,
    modifier = Modifier
      .clickable { onLayerToggle(layer) }
      .padding(horizontal = 8.dp, vertical = 6.dp)
  )
}

@Composable
fun PointPanel(
  point: MapPoint,
  onClose: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    modifier = modifier.fillMaxWidth().padding(16.dp),
    color = GlassBackground,
    shape = RoundedCornerShape(20.dp),
    border = BorderStroke(1.dp, SurfaceBorder)
  ) {
    Column(modifier = Modifier.padding(18.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(point.title, color = Color.White, fontSize = 20.sp)
        IconButton(onClick = onClose) { Text("×", color = Color.LightGray) }
      }
      if (point.description.isNotBlank()) {
        Spacer(Modifier.width(1.dp))
        Text(point.description, color = Color.LightGray, fontSize = 14.sp)
      }
    }
  }
}
