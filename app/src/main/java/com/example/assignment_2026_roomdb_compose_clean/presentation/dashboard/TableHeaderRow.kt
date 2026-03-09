package com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.ui.text.font.FontWeight

@Composable
fun TableHeaderRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(vertical = 12.dp, horizontal = 12.dp)
    ) {
        TableHeaderText("Model & Brand ", weight = 0.35f)
       // VerticalDivider()
        TableHeaderText("Vehicle Number", weight = 0.25f)
      //  VerticalDivider()
        TableHeaderText("Fuel Type", weight = 0.15f)
      //  VerticalDivider()
        TableHeaderText("Year", weight = 0.15f)
    }
}

@Composable
fun RowScope.TableHeaderText(
    text: String,
    weight: Float
) {
    Text(
        text = text,
        modifier = Modifier.weight(weight),
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
                color = Color.Black
    )
}
