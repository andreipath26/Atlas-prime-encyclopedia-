package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mapcore.ui.MapRoute
import com.example.mapcore.ui.theme.MapCoreTheme
import org.maplibre.android.MapLibre

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    MapLibre.getInstance(this)
    enableEdgeToEdge()
    setContent { MapCoreTheme { MapRoute() } }
  }
}
