package com.example.room_database.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.room_database.view.DetailSiswaScreen
import com.example.room_database.view.EditSiswaScreen
import com.example.room_database.view.EntrySiswaScreen
import com.example.room_database.view.HalamanHome
import com.example.room_database.view.route.DestinasiDetailSiswa
import com.example.room_database.view.route.DestinasiDetailSiswa.itemIdArg
import com.example.room_database.view.route.DestinasiEdit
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
            HalamanHome(navigateToItemEntry = { navController.navigate(DestinasiEntry.route)},
                navigateToItemUpdate = { navController.navigate(route = "${DestinasiDetailSiswa.route}/${it}") })
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(navigateBack = { navController.popBackStack()})
        }
        composable(DestinasiDetailSiswa.routeWithArgs,
            arguments = listOf(navArgument(name = itemIdArg){
                type = NavType.IntType
            })){
            DetailSiswaScreen(navigateToEditItem = {navController.navigate("${DestinasiEdit.route}/$it")}, navigateBack = { navController.navigateUp()})
        }
        composable(route = DestinasiEdit.routeWithArgs, arguments = listOf(navArgument(DestinasiEdit.itemIdArg) {
            type = NavType.IntType
        })) {
            EditSiswaScreen(navigateBack = {navController.popBackStack()}, onNavigateUp = { navController.navigateUp()})
        }
    }
}
