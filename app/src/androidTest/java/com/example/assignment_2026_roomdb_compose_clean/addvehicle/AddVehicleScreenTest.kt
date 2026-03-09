package com.example.assignment_2026_roomdb_compose_clean.addvehicle

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.assignment_2026_roomdb_compose_clean.dashboard.FakeVehicleRepository
import com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle.AddVehicleScreen
import com.example.assignment_2026_roomdb_compose_clean.presentation.addvehicle.AddVehicleViewModel
import junit.framework.TestCase.assertEquals

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.time.delay
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@OptIn(ExperimentalCoroutinesApi::class)
class AddVehicleViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: VehicleRepositoryTest
    private lateinit var viewModel: AddVehicleViewModel

    @Before
    fun setup() {
        repository = VehicleRepositoryTest()
        viewModel = AddVehicleViewModel(repository)
    }

    // ------------------------------------
    // TEST 1: Validation fails → no insert
    // ------------------------------------
    @Test
    fun addVehicle_doesNothing_whenFieldsAreEmpty() = runTest {

        viewModel.selectedBrand = ""
        viewModel.selectedModel = ""
        viewModel.selectedFuel = ""
        viewModel.vehicleNumber = ""
        viewModel.year = ""
        viewModel.ownerName = ""

        var doneCalled = false

        viewModel.addVehicle {
            doneCalled = true
        }

        advanceUntilIdle()

        assertTrue(repository.getSavedVehicles().isEmpty())
        assertFalse(doneCalled)
    }

    @Test
    fun addVehicle_savesVehicle_whenInputIsValid() = runTest {

        viewModel.selectedBrand = "Honda"
        viewModel.selectedModel = "Activa 6G"
        viewModel.selectedFuel = "Petrol"
        viewModel.vehicleNumber = "KA 01 AB 1234"
        viewModel.year = "2022"
        viewModel.ownerName = "Amit"

        viewModel.addVehicle {}

        advanceUntilIdle()

        val vehicles = repository.getSavedVehicles()

        assertEquals(1, vehicles.size)
        assertEquals("Honda", vehicles.first().brand)
        assertEquals("Activa 6G", vehicles.first().model)
    }

    // ------------------------------------
    // TEST 3: onDone() is called on success
    // ------------------------------------






    @Test
    fun addVehicle_savesVehicle_whenInputIsValidNew() = runBlocking {

        viewModel.selectedBrand = "Honda"
        viewModel.selectedModel = "Activa 6G"
        viewModel.selectedFuel = "Petrol"
        viewModel.vehicleNumber = "KA 01 AB 1234"
        viewModel.year = "2022"
        viewModel.ownerName = "Suchi"

        viewModel.addVehicle {}

        // Let Main dispatcher run
        kotlinx.coroutines.delay(100)

        val vehicles = repository.getSavedVehicles()

        assertEquals(1, vehicles.size)
        assertEquals("Honda", vehicles.first().brand)
        assertEquals("Activa 6G", vehicles.first().model)
    }

}
