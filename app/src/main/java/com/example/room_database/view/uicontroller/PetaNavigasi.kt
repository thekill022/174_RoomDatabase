package com.example.room_database.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.room_database.view.EntrySiswaScreen
import com.example.room_database.view.HalamanHome
import com.example.room_database.view.route.DestinasiEntry
import com.example.room_database.view.route.DestinasiHome

@Composable
fun SiswaApp(navController : NavHostController = rememberNavController(), modifier : Modifier) {
    HostNavigasi(navController = navController)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier : Modifier = Modifier
) {
    NavHost(navController = navController, startDestination = DestinasiHome.route, modifier = Modifier ) {
        composable(DestinasiHome.route) {
            HalamanHome(navigateToItemEntry = { navController.navigate(DestinasiEntry.route)}, navigateToItemUpdate = { /*TODO*/ })
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(navigateBack = { navController.popBackStack()})
        }
    }
}
