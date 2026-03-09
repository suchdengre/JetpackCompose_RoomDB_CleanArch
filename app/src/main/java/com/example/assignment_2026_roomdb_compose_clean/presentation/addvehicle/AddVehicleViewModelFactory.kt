package com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository

class AddVehicleViewModelFactory (
    private val repository: VehicleRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddVehicleViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddVehicleViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}