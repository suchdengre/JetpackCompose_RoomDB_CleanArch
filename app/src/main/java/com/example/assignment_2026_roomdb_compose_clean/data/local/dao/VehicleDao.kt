package com.example.assignment_2026_roomdb_compose_clean.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.assignment_2026_roomdb_compose_clean.data.local.entity.VehicleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleDao {

    @Query("SELECT * FROM vehicles")
    fun getVehicles(): Flow<List<VehicleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicle(vehicle: VehicleEntity)

    @Query("""
        SELECT * FROM vehicles 
        WHERE (:brand IS NULL OR brand = :brand)
        AND (:fuel IS NULL OR fuelType = :fuel)
    """)
    fun filterVehicles(
        brand: String?,
        fuel: String?
    ): Flow<List<VehicleEntity>>
}
