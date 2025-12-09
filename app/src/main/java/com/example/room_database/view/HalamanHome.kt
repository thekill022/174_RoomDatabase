package com.example.room_database.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.room_database.viewmodel.HomeViewModel
import com.example.room_database.viewmodel.provider.PenyediaViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HalamanHome(
    navigateToItemEntry: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {

}