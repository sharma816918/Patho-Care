package com.example.pathocare.data.model

data class Booking(
    val id: Int,
    val patientName: String,
    val testNames: String,
    val amount: Double,
    val status: String,
    val bookedDate: String
)