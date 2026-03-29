package com.calebragaven.developertoolkit3.navigation

import AddGadgetScreen
import GadgetsScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.calebragaven.developertoolkit3.model.DeviceInfo
import com.calebragaven.developertoolkit3.ui.FormScreen
import com.calebragaven.developertoolkit3.ui.HelloScreen
import com.calebragaven.developertoolkit3.viewmodel.UserViewModel
import com.calebragaven.developertoolkit3.ui.DeviceInfoViewModel
import com.calebragaven.developertoolkit3.ui.HomeScreen

@Composable
fun AppNavGraph(
    onExit: () -> Unit
) {
    val personVm: UserViewModel = viewModel()
    val gadgetVm: DeviceInfoViewModel = viewModel()

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onOpenForm = { navController.navigate(Routes.FORM) },
                onOpenGadgets = { navController.navigate(Routes.DEVICES) },
                onExit = onExit
            )
        }

        composable(Routes.FORM) {
            FormScreen(
                personVm = personVm,
                onContinue = { navController.navigate(Routes.HELLO) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.HELLO) {
            HelloScreen(
                personVm = personVm,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.DEVICES) {
            GadgetsScreen(
                gadgetVm = gadgetVm,
                onBack = { navController.popBackStack() },
                onAdd = { navController.navigate(Routes.ADD_DEVICE) }
            )
        }

        composable(Routes.ADD_DEVICE) {
            AddGadgetScreen(
                onBack = { navController.popBackStack() },
                onSave = { newGadget: DeviceInfo ->
                    gadgetVm.addGadget(newGadget)
                    navController.popBackStack()
                }
            )
        }
    }
}