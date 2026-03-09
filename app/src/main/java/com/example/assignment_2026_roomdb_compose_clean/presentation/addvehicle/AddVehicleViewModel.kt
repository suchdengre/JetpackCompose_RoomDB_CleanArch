package com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository
import kotlinx.coroutines.launch


class AddVehicleViewModel(
    private val repository: VehicleRepository
) : ViewModel() {

    var selectedBrand by mutableStateOf("")
    var selectedModel by mutableStateOf("")
    var selectedFuel by mutableStateOf("")
    var vehicleNumber by mutableStateOf("")
    var year by mutableStateOf("")
    var ownerName by mutableStateOf("")

    val brands = listOf("Tata", "Honda", "Hero", "Bajaj", "Yamaha", "Other")

    val models = listOf(
        "Activa 4G",
        "Activa 5G",
        "Activa 6G",
        "Activa 125",
        "Activa 125 BS6",
        "Activa H-Smart"
    )

    val fuels = listOf("Petrol", "Electric", "Diesel", "CNG")

    fun addVehicle(onDone: () -> Unit) {

        // ✅ Basic validation
        if (
            selectedBrand.isBlank() ||
            selectedModel.isBlank() ||
            selectedFuel.isBlank() ||
            vehicleNumber.isBlank() ||
            year.isBlank() ||
            ownerName.isBlank()
        ) {
            return
        }

        val vehicle = Vehicle(
            id = 0, // Room auto-generates
            brand = selectedBrand,
            model = selectedModel,
            fuelType = selectedFuel,
            vehicleNumber = vehicleNumber,
            year = year.toIntOrNull() ?: 0,
            ownerName = ownerName
        )


        viewModelScope.launch {
            repository.addVehicle(vehicle)
            onDone()
        }
    }
}
