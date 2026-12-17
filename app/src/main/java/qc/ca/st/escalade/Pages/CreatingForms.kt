package qc.ca.st.escalade.Pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.dp
import qc.ca.st.escalade.ClimbingAPI.ClimbingViewModel
import qc.ca.st.escalade.Markers.ParkMarker
import qc.ca.st.escalade.Markers.SectionMarker
import qc.ca.st.escalade.R

@Composable
fun FilterSelection(selected: String, onSelectionChanged: (String) -> Unit){
    val options = listOf(
        "Park",
        "Section",
        "Rock",
        "Boulder"
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach {
            FilterChip(
                selected = selected == it,
                onClick = {onSelectionChanged(it)},
                label = { Text(it) },
                leadingIcon = if(selected == it){
                    {
                        Icon(Icons.Default.Check, contentDescription = "")
                    }
                }
                else null
            )
        }
    }
}

@Composable
fun BasicInputForm(
    name: String, onNameChanged: (String) -> Unit,
    latitude: String, onLatitudeChanged: (String) -> Unit,
    longitude: String, onLongitudeChanged: (String) -> Unit,
    description: String, onDescriptionChanged: (String) -> Unit,
    ){
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = {onNameChanged(it)},
            label = {Text(stringResource(R.string.name_label))},
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = latitude,
            onValueChange = { newLat ->
                if(newLat.all{it.isDigit()}){
                    onLatitudeChanged(newLat)
                }
            },
            label = {Text(stringResource(R.string.latitude_label))},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = longitude,
            onValueChange = { newLong ->
                if(newLong.all{it.isDigit()}){
                    onLongitudeChanged(newLong)
                }
            },
            label = {Text(stringResource(R.string.longitude_label))},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = {onDescriptionChanged(it)},
            label = {Text(stringResource(R.string.description_label))},
            singleLine = true,
        )
    }
}

@Composable
fun CreatePark(
    name: String, onNameChanged: (String) -> Unit,
    latitude: String, onLatitudeChanged: (String) -> Unit,
    longitude: String, onLongitudeChanged: (String) -> Unit,
    description: String, onDescriptionChanged: (String) -> Unit,
){

    BasicInputForm(
        name, onNameChanged = {onNameChanged(it)},
        latitude, onLatitudeChanged = {onLatitudeChanged(it)},
        longitude, onLongitudeChanged = {onLongitudeChanged(it)},
        description, onDescriptionChanged = {onDescriptionChanged(it)},
    )
}


@Composable
fun CreateMarker(climbingViewModel: ClimbingViewModel, onDismiss: () -> Unit, onSave: () -> Unit){
    var selected by remember { mutableStateOf("Boulder") }
    var name by remember { mutableStateOf("") }
    var latitude by remember { mutableStateOf("") }
    var longitude by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = {onDismiss()},
        title = {Text(stringResource(R.string.add_marker_title) + " ${selected.lowercase()}")},
        text = {
            Column() {
                FilterSelection(selected = selected, onSelectionChanged = {selected = it})
                CreatePark(
                    name, onNameChanged = {name = it},
                    latitude, onLatitudeChanged = {latitude = it},
                    longitude, onLongitudeChanged = {longitude = it},
                    description, onDescriptionChanged = {description = it},
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (CheckForms(name, latitude, longitude, description)){
                    onSave()
                    val marker = when (selected){
                        "Park" -> ParkMarker(name = name, latitude = latitude.toDouble(), longitude = longitude.toDouble(), description = description)
                        "Section" -> SectionMarker(name = name, latitude = latitude.toDouble(), longitude = longitude.toDouble(), description = description, parentId = 0)
                        else -> ParkMarker(name = name, latitude = latitude.toDouble(), longitude = longitude.toDouble(), description = description)
                    }
                    climbingViewModel.saveElement(marker)
                }
            }){
                Text(stringResource(R.string.save_button))
            }
        },
        dismissButton = {

        }
    )
}

fun CheckForms(name: String, latitude: String, longitude: String, description: String): Boolean{
    return name.isNotEmpty() && latitude.isNotEmpty() && longitude.isNotEmpty() && description.isNotEmpty()
}