package com.example.mapcore.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import com.example.mapcore.data.MapLayer
import com.example.mapcore.data.MapPoint
import com.example.mapcore.ui.components.LayerBar
import com.example.mapcore.ui.components.PointPanel
import com.example.mapcore.ui.components.MapLibreView

@Composable
fun MapScreen(
  points: List<MapPoint>,
  activeLayers: Set<MapLayer>,
  selectedPoint: MapPoint?,
  onLayerToggle: (MapLayer) -> Unit,
  onPointSelected: (MapPoint) -> Unit,
  onDismissPoint: () -> Unit
) {
  Box(
    modifier = Modifier.fillMaxSize().background(Color(0xFF090D16))
  ) {
    MapLibreView(
      points = points,
      activeLayers = activeLayers,
      onPointSelected = onPointSelected,
      modifier = Modifier.fillMaxSize()
    )
    LayerBar(
      activeLayers = activeLayers,
      onLayerToggle = onLayerToggle
    )
    if (selectedPoint != null) {
      PointPanel(point = selectedPoint, onClose = onDismissPoint)
    }
  }
}
