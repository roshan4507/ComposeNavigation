package com.vicks.compnav.components

import android.util.Log
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.vicks.compnav.utils.getMyNavGraph
import com.vicks.compnav.viewmodel.CounterViewModel
import com.vicks.compnav.viewmodel.SharedViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComposeNavigationScaffold(
    startDestination: String,
    navController: NavHostController,
    sharedViewModel: SharedViewModel,
    counterViewModel: CounterViewModel
) {

    var isBackEnabled = remember { mutableStateOf(false) }

    navController.addOnDestinationChangedListener { controller, destination, arguments ->
        Log.i("TAG", "ComposeNavigationScaffold: ${destination.route}")

        isBackEnabled.value = destination.route == "screen-one"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text("Compose Navigation", style = MaterialTheme.typography.bodyMedium)
                },
                navigationIcon = {

                    var navIcon = if (isBackEnabled.value) {
                        Icons.Filled.Home
                    } else {
                        Icons.AutoMirrored.Filled.ArrowBack
                    }

                    IconButton(onClick = {
                        if (!isBackEnabled.value) {
                            navController.popBackStack()
                        }
                    }) {
                        Icon(imageVector = navIcon, "Home")
                    }
                }
            )
        }
    )
    { innerPaddingValues ->
        //Way 1
        /*NavHost(navController, startDestination) {
            navigationGraph(navController, paddingValues = innerPaddingValues)
        }*/

        //Way 2
        NavHost(
            navController = navController,
            graph = getMyNavGraph(
                startDestination,
                navController,
                innerPaddingValues,
                sharedViewModel,
                counterViewModel
            )
        )
    }
}




