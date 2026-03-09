package com.example.assignment_2026_roomdb_compose_clean.dashboard

import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeVehicleRepository: VehicleRepository {

    private val vehiclesFlow = MutableStateFlow(
        listOf(
            Vehicle(
                id = 1,
                brand = "Honda",
                model = "Activa 4G",
                fuelType = "Petrol",
                vehicleNumber = "KA 01 AB 1234",
                year = 2018,
                ownerName = "Amit"
            )
        )
    )

    override fun getVehicles(): Flow<List<Vehicle>> = vehiclesFlow

    override fun filterVehicles(
        brand: String?,
        fuel: String?
    ): Flow<List<Vehicle>> =
        vehiclesFlow.map { list ->
            list.filter {
                (brand == null || it.brand == brand) &&
                        (fuel == null || it.fuelType == fuel)
            }
        }

    override suspend fun addVehicle(vehicle: Vehicle) {
        vehiclesFlow.value = vehiclesFlow.value + vehicle
    }

}