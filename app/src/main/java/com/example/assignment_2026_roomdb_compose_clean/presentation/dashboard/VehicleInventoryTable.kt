package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle

@Composable
fun VehicleInventoryTable(
    vehicles: List<Vehicle>,
    onFilterClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .clip(RoundedCornerShape(12.dp))
    ) {
        // Title + Filter (as per design)
        Column (
            modifier = Modifier.padding(12.dp),

        ) {
            Text(
                text = "Vehicle Inventory List",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )
            Spacer(Modifier.width(12.dp))
            OutlinedButton(
                onClick = onFilterClick,
                shape = RoundedCornerShape(20.dp)
            ) {
               // Icon(Icons.Default.FilterList, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Filter")
            }

        }
        TableHeaderRow()

        Divider(color = Color(0xFFEAEAEA))

        LazyColumn {
            items(vehicles) { vehicle ->
                VehicleTableRow(vehicle)
                Divider(color = Color(0xFFF0F0F0))
            }
        }
    }
}

/*@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    onDismiss: () -> Unit,
    onApply: (String?, String?) -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        // filter UI here
    }
}*/
