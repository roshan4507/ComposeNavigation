package com.vicks.compnav.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AutoCounterScreen(navController: NavController, modifier: Modifier = Modifier) {

    var counter = remember {
        mutableIntStateOf(0)
    }

    var incrementCounter = {
        Log.e("TAG", "AutoCounterScreen: ${counter.value}")
        counter.intValue = counter.intValue.plus(1)
    }

    var counterState by remember {
        mutableStateOf(CounterState.NotStarted)
    }

    // We are executing this coroutine on button click event.
    // It is lifecycle aware hence it will stop execution after we close this screen.
    val coroutineScope = rememberCoroutineScope()

    //This LaunchedEffect will be called automatically when AutoCounterScreen composable get launched
    //It will get executed once.
    //The key1 parameter used to control the LaunchedEffect.
    //If we change the value then LaunchedEffect will get executed again.
    LaunchedEffect(key1 = true) {
        startCounter { incrementCounter() }
    }

    //Opposite to Launched Effect, it gets executed before closing/ about to close of composable.
    //Mainly used for clearing resources. It is lifecycle aware.
    DisposableEffect(key1 = true) {
        onDispose {
            Log.e("TAG", "AutoCounterScreen: Disposable Effect Got Executed")
        }
    }

    //Everytime the composable gets rendered the SideEffect gets executed.
    //It is not lifecycle aware
    SideEffect {
        when (counter.intValue) {
            0 -> {
                counterState = CounterState.NotStarted
            }

            10 -> {
                counterState = CounterState.Completed
            }

            else -> {
                counterState = CounterState.InProgress
            }
        }
        Log.i("TAG", "AutoCounterScreen: SideFeet Got Executed ")
    }

    Surface(
        modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                "${counter.intValue}",
                modifier = Modifier
                    .padding(20.dp)
                    .width(50.dp)
                    .height(50.dp),
                textAlign = TextAlign.Center,
                fontSize = 36.sp
            )

            Button(onClick = {
                coroutineScope.launch {
                    startCounter {
                        incrementCounter()
                    }
                }
            }) {
                Text("Start Counter")
            }

            DisplayNetworkIcon(counterState)

            Button(onClick = {
                navController.popBackStack()
            }, modifier = Modifier.padding(16.dp)) {
                Text("Go to Home Screen")
            }

        }
    }
}

suspend fun startCounter(increment: () -> Unit) {
    for (i in 0..10) {
        delay(1000)
        increment()
    }
}

enum class CounterState {
    NotStarted, InProgress, Completed
}

suspend fun fetchIconFromNetwork(counterState: CounterState): ImageVector {
    delay(200)
    when (counterState) {
        CounterState.NotStarted -> return Icons.Filled.PlayArrow
        CounterState.InProgress -> return Icons.Filled.Favorite
        CounterState.Completed -> return Icons.Filled.Check
    }
}

@Composable
fun DisplayNetworkIcon(counterState: CounterState) {

    /*var icon by remember { mutableStateOf<ImageVector?>(null) }

    LaunchedEffect(counterState) {
        icon = fetchIconFromNetwork(counterState)
    }*/

    var icon = produceState<ImageVector?>(null, counterState) {
        value = fetchIconFromNetwork(counterState)
    }

    Box(
        modifier = Modifier
            .width(40.dp)
            .height(40.dp), contentAlignment = Alignment.Center
    ) {
        icon.value?.let {
            Icon(imageVector = it, contentDescription = "", modifier = Modifier.size(40.dp))
        } ?: CircularProgressIndicator()
    }
}