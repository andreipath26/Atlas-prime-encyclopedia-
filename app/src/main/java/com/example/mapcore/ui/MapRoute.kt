package com.example.mapcore.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mapcore.ui.viewmodel.MapViewModel

@Composable
fun MapRoute(viewModel: MapViewModel = viewModel()) {
  val state = viewModel.uiState.collectAsStateWithLifecycle().value
  MapScreen(
    points = state.points,
    activeLayers = state.activeLayers,
    selectedPoint = state.selectedPoint,
    onLayerToggle = viewModel::toggleLayer,
    onPointSelected = { viewModel.selectPoint(it) },
    onDismissPoint = { viewModel.selectPoint(null) }
  )
}
