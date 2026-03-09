package com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddVehicleScreen(
    viewModel: AddVehicleViewModel,
    onDone: () -> Unit
) {
    var showBrandSheet by remember { mutableStateOf(false) }
    var showModelSheet by remember { mutableStateOf(false) }
    var showFuelSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Vehicle") },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            SectionTitle("VEHICLE DETAILS")

            Spacer(Modifier.height(12.dp))
            ClickableField(
                label = "Brand",
                value = viewModel.selectedBrand.ifEmpty { "Select a brand" },
                onClick = { showBrandSheet = true }
            )

            Spacer(Modifier.height(12.dp))
            ClickableField(
                label = "Model",
                value = viewModel.selectedModel.ifEmpty { "Select a model" },
                onClick = { showModelSheet = true }
            )

            Spacer(Modifier.height(12.dp))
            ClickableField(
                label = "Fuel Type",
                value = viewModel.selectedFuel.ifEmpty { "Select fuel type" },
                onClick = { showFuelSheet = true }
            )
            Spacer(Modifier.height(12.dp))
            TextInputField(
                label = "Vehicle Number",
                placeholder = "Enter vehicleNumber ",
                value = viewModel.vehicleNumber ,
                onValueChange = { viewModel.vehicleNumber = it }
            )

            Spacer(Modifier.height(12.dp))
            TextInputField(
                label = "Year",
                placeholder = "Enter year of purchase",
                value = viewModel.year,
                onValueChange = { viewModel.year = it }
            )

            Spacer(Modifier.height(12.dp))
            TextInputField(
                label = "Owner Name",
                placeholder = "Enter Owner Name",
                value = viewModel.ownerName,
                onValueChange = { viewModel.ownerName = it }
            )
            Spacer(Modifier.height(12.dp))
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                onClick = {
                    viewModel.addVehicle {
                        onDone()   // navigate back after save
                    }
                }
            ) {
                Text("Add Vehicle")
            }

        }
    }

    if (showBrandSheet) {
        SelectionBottomSheet(
            title = "Select Vehicle Brand",
            items = viewModel.brands,
            selectedItem = viewModel.selectedBrand,
            onItemSelected = { viewModel.selectedBrand = it },
            onDismiss = { showBrandSheet = false }
        )
    }

    if (showModelSheet) {
        SelectionBottomSheet(
            title = "Select Vehicle Model",
            items = viewModel.models,
            selectedItem = viewModel.selectedModel,
            onItemSelected = { viewModel.selectedModel = it },
            onDismiss = { showModelSheet = false }
        )
    }

    if (showFuelSheet) {
        SelectionBottomSheet(
            title = "Select Fuel Type",
            items = viewModel.fuels,
            selectedItem = viewModel.selectedFuel,
            onItemSelected = { viewModel.selectedFuel = it },
            onDismiss = { showFuelSheet = false }
        )
    }

}

@Composable
fun TextInputField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
    }
}

