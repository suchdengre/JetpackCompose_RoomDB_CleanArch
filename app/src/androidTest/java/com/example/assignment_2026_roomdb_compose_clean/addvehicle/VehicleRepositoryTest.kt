package com.example.assignment_2026_roomdb_compose_clean.addvehicle

import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class VehicleRepositoryTest : VehicleRepository {

        private val vehicles = mutableListOf<Vehicle>()

        override fun getVehicles(): Flow<List<Vehicle>> =
            flowOf(vehicles)

        override fun filterVehicles(
            brand: String?,
            fuel: String?
        ): Flow<List<Vehicle>> =
            flowOf(vehicles)

        override suspend fun addVehicle(vehicle: Vehicle) {
            vehicles.add(vehicle)
        }

        fun getSavedVehicles(): List<Vehicle> = vehicles
    }
