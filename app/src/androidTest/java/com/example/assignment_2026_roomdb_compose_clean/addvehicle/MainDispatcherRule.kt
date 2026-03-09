package com.example.assignment_2026_roomdb_compose_clean.addvehicle

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.hamcrest.Description
import org.junit.rules.TestWatcher

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule (private val dispatcher: TestDispatcher = UnconfinedTestDispatcher()
) : TestWatcher() {

    fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}