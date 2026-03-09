package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle

@Composable
fun VehicleTableRow(
    vehicle: Vehicle
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Model & Brand
        Column(modifier = Modifier.weight(0.35f)) {
            Text(
                text = vehicle.model,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )
            Text(
                text = vehicle.brand,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }

        // Vehicle Number
        Text(
            text = vehicle.vehicleNumber,
            modifier = Modifier.weight(0.25f),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )

        // Fuel Type
        Text(
            text = vehicle.fuelType,
            modifier = Modifier.weight(0.15f),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black
        )

        // Year
        Text(
            text = vehicle.year.toString(),
            modifier = Modifier.weight(0.15f),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black
        )
    }


}


