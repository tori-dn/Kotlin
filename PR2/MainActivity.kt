package ua.kpi.practical_example_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ua.kpi.practical_example_5.components.DisplayModeSelector
import ua.kpi.practical_example_5.composables.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var displayFor by remember { mutableStateOf(DisplayFor.BASIC_LEVEL) }
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column {
                        DisplayModeSelector(selected = displayFor, onSelectedChange = { displayFor = it })
                        Spacer(modifier = Modifier.height(4.dp))
                        when (displayFor) {
                            DisplayFor.BASIC_LEVEL -> BasicNavHostController()
                            DisplayFor.MIDDLE_LEVEL -> MediumNavHostController()
                            DisplayFor.ADVANCED_LEVEL -> AdvancedNavHostController()
                        }
                    }
                }
            }
        }
    }
}