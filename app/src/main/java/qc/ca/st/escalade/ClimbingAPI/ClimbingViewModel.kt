package qc.ca.st.escalade.ClimbingAPI

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import qc.ca.st.escalade.Markers.BoulderMarker
import qc.ca.st.escalade.Markers.ClimbingRouteMarker
import qc.ca.st.escalade.Markers.Markerable
import qc.ca.st.escalade.Markers.ParkElement
import qc.ca.st.escalade.Markers.ParkMarker
import qc.ca.st.escalade.Markers.SectionMarker
import qc.ca.st.escalade.Markers.WallType

enum class FilterMode{
    Section,
    Boulder,
    Climbing_route,
    No_parents,
    All,
}

class ClimbingViewModel: ViewModel() {
    var parks = MutableStateFlow<List<ParkMarker>>(emptyList())
    private val selectedParkElements = MutableStateFlow<List<ParkElement>>(emptyList())
    var selectedMarker by mutableStateOf<Markerable?>(null)

    fun getParkElement(filterMode: FilterMode): List<ParkElement>{
        when (filterMode){
            FilterMode.All -> return selectedParkElements.value

            FilterMode.Climbing_route -> return selectedParkElements.value.filter {
                it is ClimbingRouteMarker &&
                        (it.wallType == WallType.Top_rope || it.wallType == WallType.Lead || it.wallType == WallType.Traditional)
            }

            FilterMode.Boulder -> return selectedParkElements.value.filter {
                it is ClimbingRouteMarker && it.wallType == WallType.Bouldering
            }

            FilterMode.Section -> return selectedParkElements.value.filter {
                it is SectionMarker
            }

            FilterMode.No_parents -> return selectedParkElements.value.filter {
                it.parentId == -1
            }
        }
    }

    fun loadParks(){
        parks.value = listOf(ParkMarker(1, "Val-David", 46.0302, -74.1799, description = "desc val Da"))
    }

    fun loadParkElement(){
        selectedParkElements.value = listOf(
            SectionMarker(1, 1, "Les Dames", parkName = "Val-David", 46.028464, -74.196088, description = "desc dames"),
            SectionMarker(2, 1, "Les hommes",parkName = "Val-David", 46.027353, -74.194168, description = "desc hommes"),
            ClimbingRouteMarker(1, 1, "Brutus",parkName = "Val-David", SectionName = "Les Dames", BoulderName = "Élizabeth", 46.028922, -74.196328, "v7", WallType.Bouldering, description = "desc mur brutus")
        )
    }

    fun saveElement(element: Any){
        if( element is ParkMarker)parks.value = parks.value + element
        else if (element is ParkElement)selectedParkElements.value = selectedParkElements.value + element
    }
}