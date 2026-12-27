package com.example.mapcore.data

enum class MapLayer {
  PLACES,
  NATURE,
  QUESTS
}

data class MapPoint(
  val id: String,
  val title: String,
  val description: String = "",
  val layer: MapLayer,
  val latitude: Double,
  val longitude: Double
)
