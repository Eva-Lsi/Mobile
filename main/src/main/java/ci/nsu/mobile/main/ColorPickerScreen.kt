package ci.nsu.mobile.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ColorPickerScreen(vm: ColorPickerViewModel = viewModel()) {
    val s by vm.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Box(
            modifier = Modifier
                .size(120.dp)
                .background(s.color)
        )

        Text(s.hexCode)

        Slider(
            value = s.red.toFloat(),
            onValueChange = { vm.onRedChanged(it) },
            valueRange = 0f..255f
        )

        Slider(
            value = s.green.toFloat(),
            onValueChange = { vm.onGreenChanged(it) },
            valueRange = 0f..255f
        )

        Slider(
            value = s.blue.toFloat(),
            onValueChange = { vm.onBlueChanged(it) },
            valueRange = 0f..255f
        )

        Button(onClick = { vm.generateRandomColor() }) {
            Text("Random")
        }
    }
}
