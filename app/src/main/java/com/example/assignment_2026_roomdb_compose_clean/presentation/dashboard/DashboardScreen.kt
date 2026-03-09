package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onAddClick: () -> Unit,
) {
    val vehicles by viewModel.vehicles.collectAsState()
    val total by viewModel.totalVehicles.collectAsState(0)
    val ev by viewModel.totalEV.collectAsState(0)
    var showFilterSheet by remember { mutableStateOf(false) }
    var selectedVehicle by remember { mutableStateOf<Vehicle?>(null) }




    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddClick,
                icon = {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Vehicle"
                    )
                },
                text = {
                    Text("Add Vehicle")
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {


            StatsCard(total, ev)

            Spacer(modifier = Modifier.height(16.dp))





            VehicleInventoryTable(vehicles, onFilterClick = {showFilterSheet = true })
        }
    }
    if (showFilterSheet) {
        FilterBottomSheet(
            onApply = { brand, fuel ->
                viewModel.applyFilter(brand, fuel)
                showFilterSheet = false
            },
            onClear = {
                viewModel.clearFilter()
                showFilterSheet = false
            },
            onDismiss = { showFilterSheet = false }
        )
    }
}
