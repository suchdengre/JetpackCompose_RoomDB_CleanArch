package com.example.assignment_2026_roomdb_compose_clean.domain.repository

import androidx.compose.ui.util.fastMap
import com.example.assignment_2026_roomdb_compose_clean.data.local.dao.VehicleDao
import com.example.assignment_2026_roomdb_compose_clean.data.local.entity.VehicleEntity
import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface VehicleRepository {
    fun getVehicles(): Flow<List<Vehicle>>
    fun filterVehicles(brand: String?, fuel: String?): Flow<List<Vehicle>>
    suspend fun addVehicle(vehicle: Vehicle)
}
class VehicleRepositoryImpl(
    private val dao: VehicleDao
) : VehicleRepository {

    override fun getVehicles(): Flow<List<Vehicle>> =
        dao.getVehicles().map { list ->
            list.map { it.toDomain() }
        }

    override fun filterVehicles(
        brand: String?,
        fuel: String?
    ): Flow<List<Vehicle>> =
        dao.filterVehicles(brand, fuel).map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun addVehicle(vehicle: Vehicle) {
        dao.insertVehicle(vehicle.toEntity())
    }
}

fun VehicleEntity.toDomain() = Vehicle(
    id, brand, model, fuelType, vehicleNumber, year, ownerName
)

fun Vehicle.toEntity() = VehicleEntity(
    id, brand, model, fuelType, vehicleNumber, year, ownerName
)

