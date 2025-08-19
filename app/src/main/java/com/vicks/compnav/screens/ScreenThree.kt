package com.vicks.compnav.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vicks.compnav.viewmodel.SharedViewModel

@Composable
fun ScreenThree(navController: NavController, modifier: Modifier = Modifier, sharedViewModel: SharedViewModel) {
    Surface(
        modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
    ) {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )  {
            Button(onClick = {
                navController.popBackStack()
            }) {
                Text("Go to Screen Two")
            }
            Spacer(modifier = Modifier.padding(16.dp))
            Text("You're on Screen Three")
            Spacer(modifier = Modifier.padding(16.dp))
            Button(onClick = {
                navController.popBackStack(navController.graph.startDestinationId, false)
            }) {
                Text("Go to Home")
            }

        }
    }
}