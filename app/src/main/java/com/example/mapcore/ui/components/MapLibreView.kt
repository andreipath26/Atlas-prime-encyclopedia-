package com.example.mapcore.ui.components

import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.example.mapcore.data.MapLayer
import com.example.mapcore.data.MapPoint
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView
import org.maplibre.android.style.expressions.Expression.*
import org.maplibre.android.style.layers.CircleLayer
import org.maplibre.android.style.layers.SymbolLayer
import org.maplibre.android.style.layers.PropertyFactory.*
import org.maplibre.android.style.sources.GeoJsonOptions
import org.maplibre.android.style.sources.GeoJsonSource

private const val SOURCE_ID = "map-points"
private const val CLUSTERS_ID = "map-clusters"
private const val CLUSTER_COUNT_ID = "map-cluster-count"
private const val POINTS_ID = "map-points-layer"
private const val MAP_STYLE = "https://basemaps.cartocdn.com/gl/dark-matter-gl-style/style.json"

@Composable
fun MapLibreView(
  points: List<MapPoint>,
  activeLayers: Set<MapLayer>,
  onPointSelected: (MapPoint) -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val mapView = remember { MapView(context) }
  val lifecycleOwner = LocalLifecycleOwner.current

  DisposableEffect(lifecycleOwner) {
    val observer = LifecycleEventObserver { _, event ->
      when (event) {
        Lifecycle.Event.ON_START -> mapView.onStart()
        Lifecycle.Event.ON_RESUME -> mapView.onResume()
        Lifecycle.Event.ON_PAUSE -> mapView.onPause()
        Lifecycle.Event.ON_STOP -> mapView.onStop()
        Lifecycle.Event.ON_DESTROY -> mapView.onDestroy()
        else -> Unit
      }
    }
    lifecycleOwner.lifecycle.addObserver(observer)
    onDispose {
      lifecycleOwner.lifecycle.removeObserver(observer)
      mapView.onDestroy()
    }
  }

  AndroidView(factory = { mapView }, modifier = modifier) { view ->
    view.getMapAsync { map ->
      if (map.style == null) {
        map.setStyle(MAP_STYLE) { style ->
          map.cameraPosition = CameraPosition.Builder()
            .target(LatLng(0.0, 0.0))
            .zoom(1.5)
            .build()

          val source = GeoJsonSource(
            SOURCE_ID,
            GeoJsonOptions()
              .withCluster(true)
              .withClusterMaxZoom(14)
              .withClusterRadius(50)
          )
          style.addSource(source)

          style.addLayer(
            CircleLayer(CLUSTERS_ID, SOURCE_ID).apply {
              setFilter(has("point_count"))
              setProperties(
                circleColor("#3B82F6"),
                circleRadius(18f),
                circleStrokeWidth(2f),
                circleStrokeColor("#FFFFFF")
              )
            }
          )
          style.addLayer(
            SymbolLayer(CLUSTER_COUNT_ID, SOURCE_ID).apply {
              setFilter(has("point_count"))
              setProperties(
                textField(toString(get("point_count"))),
                textSize(12f),
                textColor("#FFFFFF")
              )
            }
          )
          style.addLayer(
            CircleLayer(POINTS_ID, SOURCE_ID).apply {
              setFilter(not(has("point_count")))
              setProperties(
                circleColor(
                  match(
                    get("layer"),
                    literal(MapLayer.NATURE.name), color(Color.parseColor("#10B981")),
                    literal(MapLayer.QUESTS.name), color(Color.parseColor("#F59E0B")),
                    color(Color.parseColor("#3B82F6"))
                  )
                ),
                circleRadius(7f),
                circleStrokeWidth(2f),
                circleStrokeColor("#FFFFFF")
              )
            }
          )

          updateSource(map, points, activeLayers)
          map.addOnMapClickListener { latLng ->
            val screenPoint = map.projection.toScreenLocation(latLng)
            val features = map.queryRenderedFeatures(screenPoint, POINTS_ID)
            if (features.isNotEmpty()) {
              val id = features.first().getStringProperty("id")
              points.firstOrNull { it.id == id }?.let(onPointSelected)
              true
            } else {
              val clusters = map.queryRenderedFeatures(screenPoint, CLUSTERS_ID)
              if (clusters.isNotEmpty()) {
                val cluster = clusters.first()
                val zoom = source.getClusterExpansionZoom(cluster).toDouble()
                map.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, zoom))
                true
              } else false
            }
          }
        }
      } else {
        updateSource(map, points, activeLayers)
      }
    }
  }
}

private fun updateSource(
  map: org.maplibre.android.maps.MapLibreMap,
  points: List<MapPoint>,
  activeLayers: Set<MapLayer>
) {
  val source = map.style?.getSourceAs<GeoJsonSource>(SOURCE_ID) ?: return
  val features = points
    .filter { it.layer in activeLayers }
    .map {
      org.maplibre.geojson.Feature.fromGeometry(
        org.maplibre.geojson.Point.fromLngLat(it.longitude, it.latitude)
      ).apply {
        addStringProperty("id", it.id)
        addStringProperty("layer", it.layer.name)
      }
    }
  source.setGeoJson(org.maplibre.geojson.FeatureCollection.fromFeatures(features))
}
