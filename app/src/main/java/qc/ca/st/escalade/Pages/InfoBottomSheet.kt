package qc.ca.st.escalade.Pages

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.w3c.dom.Text
import qc.ca.st.escalade.Markers.Markerable
import qc.ca.st.escalade.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import qc.ca.st.escalade.Markers.ClimbingRouteMarker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoSheet(showSheet: Boolean, markerable: Markerable?, onShowSheetChanged: (Boolean) -> Unit, onSelect: () -> Unit){
    if (showSheet && markerable != null){
        ModalBottomSheet(onDismissRequest = {onShowSheetChanged(false)}, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)) {
            Column(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(0.85f).padding(horizontal = 16.dp),
            ) {
                Row() {
                    Icon(
                        painter = painterResource(markerable.icon),
                        "icon",
                        modifier = Modifier.align(Alignment.CenterVertically)
                        )

                    Text(
                        text = markerable.name,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f).padding(16.dp).align(Alignment.CenterVertically)
                    )

                    IconButton(onClick = {onShowSheetChanged(false)}) {
                        Icon(Icons.Default.Close, contentDescription = "close")
                    }
                }
                Text(
                    text = markerable.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(8.dp)
                )

                if(!(markerable is ClimbingRouteMarker)) {
                    Button(onClick = {
                        onSelect()
                        onShowSheetChanged(false)
                    }) {
                        Text(text = stringResource(R.string.select))
                    }
                }
            }
        }
    }
}