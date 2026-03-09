package com.example.assignment_2026_roomdb_compose_clean.domain.usecase

import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository

class AddVehicleUseCase (
    private val repository: VehicleRepository
    ) {
        suspend operator fun invoke(vehicle: Vehicle) {
            repository.addVehicle(vehicle)
        }
}