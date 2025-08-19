package com.vicks.compnav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.vicks.compnav.components.ComposeNavigationScaffold
import com.vicks.compnav.viewmodel.CounterViewModel
import com.vicks.compnav.viewmodel.SharedViewModel


@Composable
fun ComposeNavigationApp(startDestination: String) {

    //NavController
    val navController = rememberNavController()
    val context = LocalContext.current
    val application = context.applicationContext as MyApp


    //We shifted below commented code to Scaffold

    //NavHost
    //Way 1
    /* NavHost(navController, "screen-one") {
         navigationGraph(navController)
     }*/

    //Way 2
    //NavHost(navController, getMyNavGraph(navController))

    //Shared ViewModel without repository
    /*val sharedViewModel = remember {
        SharedViewModel()
    }*/

    //Shared ViewModel with repository
    val sharedViewModel = remember {
        SharedViewModel(application.getRepository())
    }

    //By creating viewModel using this approach, we make it to survive the configuration changes
    val counterViewModel: CounterViewModel = viewModel()

    ComposeNavigationScaffold(startDestination, navController, sharedViewModel, counterViewModel)
}

//NavGraph
//we can use any name for function, here we used navigationGraph
/*fun NavGraphBuilder.navigationGraph(navController: NavController) {

    composable("screen-one") {
        ScreenOne(navController)
    }

    composable("screen-two") {
        ScreenTwo(navController)
    }

    composable("screen-three") {
        ScreenThree(navController)
    }
}*/

/*
fun getMyNavGraph(controller: NavController): NavGraph {
    return controller.createGraph("screen-one") {
        composable("screen-one") {
            ScreenOne(controller)
        }

        composable("screen-two") {
            ScreenTwo(controller)
        }

        composable("screen-three") {
            ScreenThree(controller)
        }
    }
}*/
