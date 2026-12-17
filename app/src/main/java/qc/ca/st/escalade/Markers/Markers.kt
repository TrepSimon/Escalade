package qc.ca.st.escalade.Markers

import qc.ca.st.escalade.R


sealed interface ParkElement{
    val parentId: Int
}
sealed interface Markerable{
    val latitude: Double
    val longitude: Double
    val name: String
    val icon: Int
    val description: String
}

data class ParkMarker(
    val id: Int = 0,
    override val name: String,
    override val latitude: Double,
    override val longitude: Double,
    override val icon: Int = R.drawable.park_icon,
    override val description: String,
): Markerable

data class SectionMarker(
    val id: Int = 0,
    override val parentId: Int,
    override val name: String,
    val parkName: String = "",
    override val latitude: Double,
    override val longitude: Double,
    override val icon: Int = R.drawable.mountain_range_icon,
    override val description: String,
): ParkElement, Markerable

//Une roche complete
data class BoulderMarker(
    val id: Int = 0,
    override val parentId: Int = -1,
    override val name: String,
    val parkName: String = "",
    val sectionName: String = "",
    override val latitude: Double,
    override val longitude: Double,
    override val icon: Int = R.drawable.boulder_icon,
    override val description: String,
): ParkElement, Markerable

enum class WallType(val routeClimgbingIcon: Int) {
    Bouldering(R.drawable.bouldering_icon),
    Top_rope(R.drawable.rope_climbing_icon),
    Lead(R.drawable.rope_climbing_icon),
    Traditional(R.drawable.traditional_climbing_icon),
}
//Un mur
data class ClimbingRouteMarker(
    val id: Int = 0,
    override val parentId: Int = -1,
    override val name: String,
    val parkName: String = "",
    val SectionName: String = "",
    val BoulderName: String,
    override val latitude: Double,
    override val longitude: Double,
    val grade: String,
    val wallType: WallType,
    override val icon: Int = wallType.routeClimgbingIcon,
    override val description: String,
): ParkElement, Markerable