package com.example.antharjala.ui.screens

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView

import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback

import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.heatmaps.HeatmapTileProvider
import com.google.android.gms.maps.model.TileOverlayOptions

class HeatMapContainer : OnMapReadyCallback {

    lateinit var mapView: MapView

    override fun onMapReady(googleMap: com.google.android.gms.maps.GoogleMap) {

        val heatMapPoints = mutableListOf<LatLng>()

        BorewellRepository.borewellList.forEach {

            heatMapPoints.add(
                LatLng(
                    it.latitude,
                    it.longitude
                )
            )
        }

        val provider =
            HeatmapTileProvider.Builder()
                .data(heatMapPoints)
                .build()

        googleMap.addTileOverlay(
            TileOverlayOptions().tileProvider(provider)
        )

        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(
                LatLng(12.9716, 77.5946),
                10f
            )
        )
    }
}

@Composable
fun HeatMapScreen() {

    AndroidView(
        factory = { context ->

            val mapView = MapView(context)

            mapView.onCreate(Bundle())

            val heatMapContainer = HeatMapContainer()

            heatMapContainer.mapView = mapView

            mapView.getMapAsync(heatMapContainer)

            mapView
        }
    )
}
