package com.vicks.compnav.utils

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.compose.composable
import androidx.navigation.createGraph
import com.vicks.compnav.screens.AutoCounterScreen
import com.vicks.compnav.screens.CounterScreen
import com.vicks.compnav.screens.ScreenOne
import com.vicks.compnav.screens.ScreenThree
import com.vicks.compnav.screens.ScreenTwo
import com.vicks.compnav.viewmodel.CounterViewModel
import com.vicks.compnav.viewmodel.SharedViewModel

/*fun NavGraphBuilder.navigationGraph(
    navController: NavHostController,
    paddingValues: PaddingValues
) {

    composable("screen-one") {
        ScreenOne(navController, modifier = Modifier.padding(paddingValues))
    }

    composable("screen-two/{data}") {
        val data = it.arguments?.getString("data") ?: "No Data"
        navController.currentBackStackEntry?.arguments?.apply {
            putString("data", data)
        }
        ScreenTwo(navController, modifier = Modifier.padding(paddingValues))
    }

    composable("screen-three") {
        ScreenThree(navController, modifier = Modifier.padding(paddingValues))
    }
}*/


fun getMyNavGraph(
    startDestination: String,
    controller: NavController,
    paddingValues: PaddingValues,
    sharedViewModel: SharedViewModel,
    counterViewModel: CounterViewModel
): NavGraph {
    return controller.createGraph(startDestination) {
        composable("screen-one") {
            ScreenOne(controller, modifier = Modifier.padding(paddingValues), sharedViewModel)
        }

        //For passing data using bundle
        /*composable("screen-two/{data}") {
            val data = it.arguments?.getString("data") ?: "No Data"
            controller.currentBackStackEntry?.arguments?.apply {
                putString("data", data)
            }
            ScreenTwo(controller, modifier = Modifier.padding(paddingValues))
        }*/

        //For passing data using repository
        /*composable("screen-two/{rollNo}") {
            val rollNo = it.arguments?.getString("rollNo") ?: "0"
            val data = rollNo.toInt()
            controller.currentBackStackEntry?.arguments?.apply {
                putInt("rollNo", data)
            }
            ScreenTwo(controller, modifier = Modifier.padding(paddingValues), sharedViewModel)
        }*/

        //Using SharedViewModel
        composable("screen-two") {
            ScreenTwo(controller, modifier = Modifier.padding(paddingValues), sharedViewModel)
        }

        composable("screen-three") {
            ScreenThree(controller, modifier = Modifier.padding(paddingValues), sharedViewModel)
        }

        composable("screen-counter") {
            CounterScreen(controller, modifier = Modifier.padding(paddingValues),counterViewModel)
        }

        composable("screen-auto-counter") {
            AutoCounterScreen(
                controller, modifier = Modifier.padding(paddingValues))
        }
    }
}