package com.example.room_database.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.room_database.repository.AplikasiSiswa
import com.example.room_database.viewmodel.DetailViewModel
import com.example.room_database.viewmodel.EditViewModel
import com.example.room_database.viewmodel.EntryViewModel
import com.example.room_database.viewmodel.HomeViewModel

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            val aplikasi = aplikasiSiswa()
            HomeViewModel(
                aplikasi.container.repositoriSiswa
            )
        }
        initializer {
            val aplikasi = aplikasiSiswa()
            EntryViewModel(
                aplikasi.container.repositoriSiswa
            )
        }
        initializer {
            val aplikasi = aplikasiSiswa()
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasi.container.repositoriSiswa
            )
        }
        initializer {
            val aplikasi = aplikasiSiswa()
            EditViewModel(
                this.createSavedStateHandle(),
                aplikasi.container.repositoriSiswa
            )
        }
    }
}

fun CreationExtras.aplikasiSiswa(): AplikasiSiswa = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiSiswa)