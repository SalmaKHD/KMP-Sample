package com.sadadpsp.myporject

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sadadpsp.myporject.rocket.MainViewModel

@Composable
@Preview
fun App() {
    TimeZoneComponent()
}

@Composable
fun GreetingComponent(mainViewModel: MainViewModel) {
    MaterialTheme {
        // Collects the value of greetingList from the ViewModel's flow
        // and represents it as a composable state in a lifecycle-aware manner
        val greetings by mainViewModel.greetingList.collectAsStateWithLifecycle()

        // Presents greeting phrases as a column, separated by dividers
        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            greetings.forEach { greeting ->
                Text(greeting)
                HorizontalDivider()
            }
        }
    }
}

@Composable
@Preview
fun TimeZoneComponent() {
    MaterialTheme {
        var timeAtLocation by remember { mutableStateOf("No location selected") }

        // Declares the UI as a column that holds
        // a text label above a button
        Column(
            // Basic layout improvements that make sure that the Column()
            // fills all available space without overlapping the system bars
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize(),
        ) {
            // Declares a Text() that observes the timeAtLocation state
            Text(timeAtLocation)
            Text(timeAtLocation)
            Text(timeAtLocation)
            // Declares a Button() that also observes the timeAtLocation state
            // but shows a hardcoded time for now
            Button(onClick = { timeAtLocation = "13:30" }) {
                Text("Show Time At Location")
            }
        }
    }
}