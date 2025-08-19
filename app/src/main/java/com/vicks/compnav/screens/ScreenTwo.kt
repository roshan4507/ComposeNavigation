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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vicks.compnav.MyApp
import com.vicks.compnav.viewmodel.SharedViewModel

@Composable
fun ScreenTwo(
    navController: NavController,
    modifier: Modifier = Modifier,
    sharedViewModel: SharedViewModel
) {

    val context = LocalContext.current
    val myApplication = context.applicationContext as MyApp

    Surface(
        modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = {
                navController.popBackStack()
            }) {
                Text("Back to Screen One")
            }
            Spacer(modifier = Modifier.padding(16.dp))


            //Using Bundled Data
            //val receivedData = navController.currentBackStackEntry?.arguments?.getString("data")

            //Using Repository
            /*val receivedData = navController.currentBackStackEntry?.arguments?.getString("rollNo") ?: "0"
            val rollNo = receivedData.toInt()
            val student = myApplication.getRepository().getStudent(rollNo)
            Text("You're on Screen Two and \n received student details of ' ${student.name} ' ")*/

            Text(
                "You're on Screen Two and \n received student details of  \n ' ${sharedViewModel.getStudent()} ' ",
                modifier = Modifier.padding(16.dp)
            )
            Spacer(modifier = Modifier.padding(16.dp))
            Button(onClick = {
                navController.navigate("screen-three")
            }) {
                Text("Go to Screen Three")
            }
        }
    }
}