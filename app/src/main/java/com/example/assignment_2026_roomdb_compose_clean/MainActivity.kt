package com.example.assignment_2026_roomdb_compose_clean

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.assignment_2026_roomdb_compose_clean.data.local.AppDatabase
import com.example.assignment_2026_roomdb_compose_clean.domain.repository.VehicleRepositoryImpl
import com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle.AddVehicleViewModel
import com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle.AddVehicleViewModelFactory
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardScreen
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardViewModel
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardViewModelFactory
import com.example.assignment_2026_roomdb_compose_clean.presentation.navigation.AppNavGraph
import com.example.assignment_2026_roomdb_compose_clean.ui.theme.Assignment_2026_Roomdb_Compose_CleanTheme

class MainActivity : ComponentActivity() {
    private val dashboardViewModel: DashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ✅ Create Room DB
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "vehicle_db"
        ).build()

        // ✅ Repository
        val repository = VehicleRepositoryImpl(db.vehicleDao())

        // ✅ Dashboard ViewModel
        val dashboardViewModel = ViewModelProvider(
            this,
            DashboardViewModelFactory(repository)
        )[DashboardViewModel::class.java]

        // ✅ Add Vehicle ViewModel
        val addVehicleViewModel = ViewModelProvider(
            this,
            AddVehicleViewModelFactory(repository)
        )[AddVehicleViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            Assignment_2026_Roomdb_Compose_CleanTheme {
                AppNavGraph(
                     dashboardViewModel,
                    addVehicleViewModel
                )

            }

        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Assignment_2026_Roomdb_Compose_CleanTheme {
        Greeting("Android")
    }
}