package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import android.graphics.Color
import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.PathSegment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    onApply: (String?, String?) -> Unit,
    onClear: () -> Unit,
    onDismiss: () -> Unit
) {

    var selectedTab by remember { mutableStateOf(FilterTab.BRAND) }
    var selectedBrand by remember { mutableStateOf<String?>(null) }
    var selectedFuel by remember { mutableStateOf<String?>(null) }

    val brands = listOf("Tata", "Honda", "Hero", "Bajaj", "Yamaha", "Other")
    val fuels = listOf("Petrol", "Electric", "Diesel", "CNG")

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(modifier = Modifier.fillMaxWidth()) {

            // 🔹 Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Filter", style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = onDismiss) {
                    //Icon(PathSegment.Type.Close, contentDescription = "Close")
                }
            }

            Divider()

            // 🔹 Body
            Row(modifier = Modifier.height(280.dp)) {

                // LEFT TABS
                Column(
                    modifier = Modifier
                        .width(110.dp)
                        .fillMaxHeight()
                        //.background(Color(0xFFF7F7F7))
                ) {
                    FilterTabItem(
                        text = "Brand",
                        selected = selectedTab == FilterTab.BRAND,
                        onClick = { selectedTab = FilterTab.BRAND }
                    )
                    FilterTabItem(
                        text = "Fuel Type",
                        selected = selectedTab == FilterTab.FUEL,
                        onClick = { selectedTab = FilterTab.FUEL }
                    )
                }

                Divider(modifier = Modifier.fillMaxHeight().width(1.dp))

                // RIGHT LIST
                LazyColumn(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(12.dp)
                ) {
                    val items =
                        if (selectedTab == FilterTab.BRAND) brands else fuels

                    items(items) { item ->
                        FilterOptionRow(
                            text = item,
                            selected =
                            if (selectedTab == FilterTab.BRAND)
                                item == selectedBrand
                            else
                                item == selectedFuel,
                            onClick = {
                                if (selectedTab == FilterTab.BRAND)
                                    selectedBrand = item
                                else
                                    selectedFuel = item
                            }
                        )
                    }
                }
            }

            Divider()

            // 🔹 Bottom buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedBrand = null
                        selectedFuel = null
                        onClear()
                    }
                ) {
                    Text("Clear all")
                }

                Spacer(Modifier.width(12.dp))

                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onApply(selectedBrand, selectedFuel)
                    }
                )
                {
                    Text("Apply")
                }
            }
        }
    }
}
@Composable
fun FilterTabItem(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Text(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        /*color = if (selected)
            MaterialTheme.colorScheme.primary
        else
            Color.BLACK,*/
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
    )
}
enum class FilterTab {
    BRAND, FUEL
}
@Composable
fun FilterOptionRow(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            modifier = Modifier.weight(1f)
        )
        RadioButton(
            selected = selected,
            onClick = null
        )
    }
}

