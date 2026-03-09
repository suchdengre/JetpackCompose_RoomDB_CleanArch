package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.Collections.emptyList

class DashboardViewModel(
    private val repository: VehicleRepository
) : ViewModel() {

    private val _brand = MutableStateFlow<String?>(null)
    private val _fuel = MutableStateFlow<String?>(null)

    val vehicles = combine(_brand, _fuel) { brand, fuel ->
        brand to fuel
    }.flatMapLatest { (brand, fuel) ->
        repository.filterVehicles(brand, fuel)
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val totalVehicles = vehicles.map { it.size }
    val totalEV = vehicles.map { list ->
        list.count { it.fuelType == "Electric" }
    }

    fun applyFilter(brand: String?, fuel: String?) {
        _brand.value = brand
        _fuel.value = fuel
    }

    fun clearFilter() {
        _brand.value = null
        _fuel.value = null
    }
}
