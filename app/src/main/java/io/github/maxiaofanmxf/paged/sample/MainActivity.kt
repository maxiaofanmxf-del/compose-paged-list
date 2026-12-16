package io.github.maxiaofanmxf.paged.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    SampleApp()
                }
            }
        }
    }
}

private enum class DemoDestination {
    Home,
    Column,
    Grid,
}

@Composable
private fun SampleApp() {
    var destination by rememberSaveable { mutableStateOf(DemoDestination.Home) }

    when (destination) {
        DemoDestination.Home -> HomeScreen(
            onColumn = { destination = DemoDestination.Column },
            onGrid = { destination = DemoDestination.Grid },
        )
        DemoDestination.Column -> PagedColumnDemo(onBack = { destination = DemoDestination.Home })
        DemoDestination.Grid -> PagedGridDemo(onBack = { destination = DemoDestination.Home })
    }
}

@Composable
private fun HomeScreen(
    onColumn: () -> Unit,
    onGrid: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Compose Paged",
            style = MaterialTheme.typography.headlineMedium,
        )
        Button(
            onClick = onColumn,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("1. PagedColumn")
        }
        Button(
            onClick = onGrid,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("2. PagedGrid")
        }
    }
}
