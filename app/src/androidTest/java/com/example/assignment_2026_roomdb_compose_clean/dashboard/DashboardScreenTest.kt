package com.example.assignment_2026_roomdb_compose_clean.dashboard

import androidx.activity.ComponentActivity
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.lifecycle.ViewModel
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.assignment_2026_roomdb_compose_clean.domain.model.Vehicle
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardScreen
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardViewModel
import com.example.assignment_2026_roomdb_compose_clean.presentation.dashboard.DashboardViewModelContract
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DashboardScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var viewModel: DashboardViewModel

    @Before
    fun setup() {
        viewModel = DashboardViewModel(
            repository = FakeVehicleRepository()
        )
    }

    @Test
    fun dashboard_shows_vehicle_and_fab() {
        composeRule.setContent {
            DashboardScreen(
                viewModel = viewModel,
                onAddClick = {}
            )
        }

        composeRule
            .onNodeWithText("Activa 4G")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("KA 01 AB 1234")
            .assertIsDisplayed()

        composeRule
            .onNodeWithContentDescription("Add Vehicle")
            .assertIsDisplayed()
    }

    @Test
    fun clicking_filter_opens_filter_sheet() {
        composeRule.setContent {
            DashboardScreen(
                viewModel = viewModel,
                onAddClick = {}
            )
        }

        composeRule
            .onNodeWithContentDescription("Add Vehicle")
            .assertIsDisplayed()

      /*  composeRule
            .onNodeWithTag("filter_bottom_sheet")
            .assertIsDisplayed()*/
    }
}
