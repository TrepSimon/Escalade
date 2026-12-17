package qc.ca.st.escalade.Pages

import android.content.Context
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import qc.ca.st.escalade.ClimbingAPI.ClimbingViewModel
import qc.ca.st.escalade.ClimbingAPI.FilterMode
import qc.ca.st.escalade.Markers.BoulderMarker
import qc.ca.st.escalade.Markers.Markerable
import qc.ca.st.escalade.Markers.ParkElement
import qc.ca.st.escalade.Markers.ParkMarker
import qc.ca.st.escalade.Markers.SectionMarker

fun ShowMarker(mapView: MapView, context: Context, markers: List<Markerable>, onMarkerSelected: (Markerable) -> Unit){
    mapView.overlays.clear()

    markers.forEach {
        val marker = Marker(mapView).apply {
            position = GeoPoint(it.latitude, it.longitude)
            title = it.name
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            icon = ContextCompat.getDrawable(context, it.icon)
            setOnMarkerClickListener { marker, view ->
                onMarkerSelected(it)
                true
            }
        }
        mapView.overlays.add(marker)
    }
    mapView.invalidate()

}

@Composable
fun OpenStreetMap(
    modifier: Modifier = Modifier,
    latitude: Double = 46.0302,
    longitude: Double = -74.1799,
    zoomLevel: Double = 15.0,
) {
    val climbingViewModel: ClimbingViewModel = viewModel()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var showInfo by remember { mutableStateOf(false) }
    var localSelectedMarker by remember { mutableStateOf<Markerable?>(null) }

    LaunchedEffect(Unit) {
        val prefs = context.getSharedPreferences("ca.qc.st.escalade", Context.MODE_PRIVATE)
        Configuration.getInstance().load(context, prefs)
        Configuration.getInstance().userAgentValue = context.packageName
    }
    val mapView = remember {
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(zoomLevel)
            controller.setCenter(GeoPoint(latitude, longitude))
        }
    }

    LaunchedEffect(climbingViewModel.selectedMarker) {
        val marker = climbingViewModel.selectedMarker
        Log.i("APP", "marker: ${marker}")

        if (marker == null) {
            climbingViewModel.loadParks()
            ShowMarker(mapView, context, climbingViewModel.parks.value, onMarkerSelected = {
                //if (it is ParkMarker)climbingViewModel.selectedMarker = it
                localSelectedMarker = it
                showInfo = true
            })
        }
        else if (marker is ParkMarker){
            climbingViewModel.loadParkElement()
            ShowMarker(mapView, context,
                climbingViewModel.getParkElement(FilterMode.Section) as List<Markerable>,
                onMarkerSelected = {
                    //if (it is ParkElement)climbingViewModel.selectedMarker = it
                    localSelectedMarker = it
                    showInfo = true
                }
            )
        }
        else if (marker is SectionMarker) {
            ShowMarker(mapView, context,
                climbingViewModel.getParkElement(FilterMode.Boulder) as List<Markerable>,
                onMarkerSelected = {
                    //if (it is ParkElement)climbingViewModel.selectedMarker = it
                    localSelectedMarker = it
                    showInfo = true
                }
            )
        }
        else if (marker is BoulderMarker){
            ShowMarker(mapView, context,
                climbingViewModel.getParkElement(FilterMode.Climbing_route) as List<Markerable>,
                onMarkerSelected = {
                    //if (it is ParkElement)climbingViewModel.selectedMarker = it
                    localSelectedMarker = it
                    showInfo = true
                }
            )
        }
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDetach()
        }
    }
    AndroidView(
        modifier = modifier,
        factory = { mapView }
    )

    InfoSheet(
        showInfo,
        localSelectedMarker,
        onShowSheetChanged = {showInfo = it},
        onSelect = {
            Log.i("APP_TEST", "local: ${localSelectedMarker}")
            climbingViewModel.selectedMarker = localSelectedMarker
            localSelectedMarker = null
        }
    )

}