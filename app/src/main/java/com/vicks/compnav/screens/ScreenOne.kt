package com.vicks.compnav.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vicks.compnav.components.SampleDialog
import com.vicks.compnav.data.Student
import com.vicks.compnav.viewmodel.SharedViewModel


@Composable
fun ScreenOne(
    navController: NavController,
    modifier: Modifier = Modifier,
    sharedViewModel: SharedViewModel
) {

    val isDialogVisible = remember { mutableStateOf(false) }

    val dialogData = remember { mutableStateOf("") }

    when {
        isDialogVisible.value -> {
            SampleDialog(
                onDismissRequest = { isDialogVisible.value = false },
                onConfirmation = { isDialogVisible.value = false },
                dialogTitle = "Sample Dialog for Demo",
                dialogText = "This is dialog description",
                icon = Icons.Filled.Info,
                onData = { data -> dialogData.value = data }
            )
        }
    }

    when {
        !isDialogVisible.value && dialogData.value.isNotEmpty() -> {
            Toast.makeText(navController.context, dialogData.value, Toast.LENGTH_SHORT).show()
        }
    }

    val sampleStudent = Student("Sample", 10, 10, 10)

    Surface(
        modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Code For Repository
            /*val rollNo = 3
            Text("You're on Screen One")
            Spacer(modifier = Modifier.padding(16.dp))
            Button(onClick = {
                navController.navigate("screen-two/$rollNo")
            }) {
                Text("Go To Screen Two")
            }*/

            //Code for Shared ViewModel
            /* Text("You're on Screen One")
             Spacer(modifier = Modifier.padding(16.dp))
             Button(onClick = {
                 sharedViewModel.student.value = sampleStudent
                 navController.navigate("screen-two")
             }) {
                 Text("Go To Screen Two")
             }*/

            //Code for ViewModel and Repository
            Text("You're on Screen One")
            Spacer(modifier = Modifier.padding(16.dp))
            Button(onClick = {
                sharedViewModel.rollNo.value = 3
                navController.navigate("screen-two")
            }) {
                Text("Go To Screen Two")
            }
            Button(onClick = {
                isDialogVisible.value = true
            }) {
                Text("Show Dialog")
            }
            Button(onClick = {
                navController.navigate("screen-counter")
            }) {
                Text("Counter Screen")
            }
            Button(onClick = {
                navController.navigate("screen-auto-counter")
            }) {
                Text("Auto Counter Screen")
            }
        }
    }
}