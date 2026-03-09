package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import kotlinx.coroutines.flow.StateFlow

interface DashboardViewModelContract {

    val vehicles: StateFlow<List<Vehicle>>
    val totalVehicles: StateFlow<Int>
    val totalEV: StateFlow<Int>

    fun applyFilter(brand: String?, fuel: String?)
    fun clearFilter()
}