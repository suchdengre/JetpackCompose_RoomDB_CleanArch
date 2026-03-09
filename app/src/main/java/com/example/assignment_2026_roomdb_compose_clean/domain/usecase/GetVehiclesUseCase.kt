package com.example.assignment_2026_roomdb_compose_clean.domain.usecase

import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository

class GetVehiclesUseCase
    (
    private val repository: VehicleRepository
    ) {
        operator fun invoke() = repository.getVehicles()
}