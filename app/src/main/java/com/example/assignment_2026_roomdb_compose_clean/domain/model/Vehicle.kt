package com.example.assignment_2026_roomdb_compose_clean.domain.model

data class Vehicle(
    val id: Int,
    val brand: String,
    val model: String,
    val fuelType: String,
    val vehicleNumber: String,
    val year: Int,
    val ownerName: String
)
