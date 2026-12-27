package com.example.mapcore.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.mapcore.data.MapLayer
import com.example.mapcore.data.MapPoint

data class MapUiState(
  val points: List<MapPoint> = emptyList(),
  val activeLayers: Set<MapLayer> = MapLayer.entries.toSet(),
  val selectedPoint: MapPoint? = null
)

class MapViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(MapUiState())
  val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

  fun setPoints(points: List<MapPoint>) {
    _uiState.update { it.copy(points = points) }
  }

  fun toggleLayer(layer: MapLayer) {
    _uiState.update {
      val layers = if (layer in it.activeLayers) it.activeLayers - layer
      else it.activeLayers + layer
      it.copy(activeLayers = layers)
    }
  }

  fun selectPoint(point: MapPoint?) {
    _uiState.update { it.copy(selectedPoint = point) }
  }
}
