package com.example.assignment_2026_roomdb_compose_clean.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle.AddVehicleScreen
import com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle.AddVehicleViewModel
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardScreen
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardViewModel

@Composable
fun AppNavGraph(dashboardViewModel: DashboardViewModel,
                addVehicleViewModel: AddVehicleViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.DASHBOARD
    ) {

        composable(NavRoutes.DASHBOARD) {
            DashboardScreen(
                viewModel = dashboardViewModel,
                onAddClick = {
                    navController.navigate(NavRoutes.ADD_VEHICLE)
                }
            )
        }

       composable(NavRoutes.ADD_VEHICLE) {
            AddVehicleScreen(
                viewModel = addVehicleViewModel,
                onDone = {
                    navController.popBackStack()
                }
            )
        }
    }
}
