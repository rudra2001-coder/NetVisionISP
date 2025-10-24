package com.rudra.netvisionisp.ui.map

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import com.rudra.netvisionisp.R

@Composable
fun NetworkMapScreen(
    viewModel: MapViewModel = hiltViewModel()
) {
    val nodes by viewModel.nodes.collectAsState()
    val links by viewModel.links.collectAsState()
    val cameraPositionState = rememberCameraPositionState()

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(mapType = MapType.NORMAL)
    ) {
        // Draw Links
        links.forEach { link ->
            Polyline(
                points = listOf(
                    LatLng(link.sourceLat, link.sourceLng),
                    LatLng(link.targetLat, link.targetLng)
                ),
                color = if (link.status == "up") Color.Green else Color.Red,
                width = 5f
            )
        }
        // Draw Nodes
        nodes.forEach { node ->
            Marker(
                state = MarkerState(position = LatLng(node.lat, node.lng)),
                title = node.name,
                snippet = "IP: ${node.ip}",
                icon = bitmapDescriptorFromVector(
                    context = LocalContext.current,
                    vectorResId = if (node.status == "up") R.drawable.ic_router_online else R.drawable.ic_router_offline
                )
            )
        }
    }
}

private fun bitmapDescriptorFromVector(context: Context, vectorResId: Int): BitmapDescriptor? {
    val vectorDrawable = ContextCompat.getDrawable(context, vectorResId)
    vectorDrawable!!.setBounds(0, 0, vectorDrawable.intrinsicWidth, vectorDrawable.intrinsicHeight)
    val bitmap = Bitmap.createBitmap(
        vectorDrawable.intrinsicWidth,
        vectorDrawable.intrinsicHeight,
        Bitmap.Config.ARGB_8888
    )
    val canvas = Canvas(bitmap)
    vectorDrawable.draw(canvas)
    return BitmapDescriptorFactory.fromBitmap(bitmap)
}
