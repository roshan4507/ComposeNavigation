package com.vicks.compnav.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.vicks.compnav.viewmodel.CounterViewModel


@Composable
fun CounterScreen(
    navController: NavController, modifier: Modifier = Modifier, counterViewModel: CounterViewModel
) {

    // Below code commented since below logic moved to ViewModel

    //val context = LocalContext.current

    //It will not maintain counter value if configuration change happen
    //var counter by remember { mutableIntStateOf(0) }

    //It will maintain counter value if configuration change happen
    /*var counter by rememberSaveable { mutableIntStateOf(0) }

    var increaseCounter = {
        counter++
        Log.i("MainActivity", "Increase counter: $counter")
    }

    var decreaseCounter = {
        if (counter == 0) {
            Toast.makeText(context, "Counter cannot be less than 0", Toast.LENGTH_SHORT).show()
        } else {
            counter--
        }
    }*/

    counterViewModel.counter.observeAsState().value.let {
        Log.i("TAG", "${counterViewModel.counter.value}")
    }

    counterViewModel.error.observeAsState().value.let {
        if(counterViewModel.error.value != null && counterViewModel.error.value!!.isNotEmpty()){
            Toast.makeText(LocalContext.current, "${counterViewModel.error.value}", Toast.LENGTH_SHORT).show()
        }
    }

    Surface(
        modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = {
                    counterViewModel.decreaseCounter.invoke()
                }) {
                    Text("Decrement")
                }
                Spacer(modifier = Modifier.size(16.dp))
                Text("${counterViewModel.counter.value}", modifier = Modifier.padding(10.dp))
                Spacer(modifier = Modifier.size(16.dp))
                Button(onClick = {
                    counterViewModel.increaseCounter.invoke()
                }) {
                    Text("Increment")
                }
            }

            Button(onClick = {
                navController.popBackStack()
            }, modifier = Modifier.padding(16.dp)) {
                Text("Go to Home Screen")
            }

        }
    }
}