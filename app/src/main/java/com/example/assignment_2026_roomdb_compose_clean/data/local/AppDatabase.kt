package com.example.assignment_2026_roomdb_compose_clean.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.assignment_2026_roomdb_compose_clean.data.local.dao.VehicleDao
import com.example.assignment_2026_roomdb_compose_clean.data.local.entity.VehicleEntity

@Database(
    entities = [VehicleEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vehicleDao(): VehicleDao
}
