package qc.ca.st.escalade.Pages

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.w3c.dom.Text
import qc.ca.st.escalade.Markers.Markerable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoSheet(showSheet: Boolean, markerable: Markerable?, onShowSheetChanged: (Boolean) -> Unit){
    Log.i("APP", "${showSheet} //// ${markerable}")
    if (showSheet && markerable != null){
        ModalBottomSheet(onDismissRequest = {onShowSheetChanged(false)}, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)) {
            Column(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(0.85f),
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
                        modifier = Modifier.padding(16.dp).align(Alignment.CenterVertically)
                    )
                }
                Text(
                    text = markerable.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}