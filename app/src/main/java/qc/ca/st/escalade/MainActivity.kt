package qc.ca.st.escalade

import android.os.Bundle
import android.widget.GridLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import qc.ca.st.escalade.ClimbingAPI.ClimbingViewModel
import qc.ca.st.escalade.Pages.CreateMarker
import qc.ca.st.escalade.Pages.OpenStreetMap
import qc.ca.st.escalade.ui.theme.EscaladeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EscaladeTheme {
                App()
            }
        }
    }
}

@Composable
fun App(){
    var extended by remember { mutableStateOf(false) }
    var climbingViewModel: ClimbingViewModel = viewModel()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box() {
            OpenStreetMap(Modifier.padding(innerPadding), climbingViewModel = climbingViewModel)

            FloatingActionButton(onClick = {
                extended = true
            }, modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "")
            }

            if(extended){
                CreateMarker(
                    onDismiss = {extended = false},
                    onSave = {
                        extended = false
                    },
                    climbingViewModel = climbingViewModel
                )
            }
        }
    }
}