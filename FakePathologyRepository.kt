package com.example.pathocare.data.repo

import com.example.pathocare.data.model.Booking
import com.example.pathocare.data.model.TestItem

object FakePathologyRepository {

    fun getCategories(): List<String> {
        return listOf(
            "Blood",
            "Diabetes",
            "Thyroid",
            "Vitamin",
            "Heart",
            "Kidney",
            "Liver",
            "Women Care"
        )
    }

    fun getTests(): List<TestItem> {
        return listOf(
            TestItem(
                1,
                "Complete Blood Count (CBC)",
                "Blood",
                299.0,
                "Measures red cells, white cells, platelets and hemoglobin.",
                "No special preparation required.",
                "Same Day"
            ),
            TestItem(
                2,
                "Blood Sugar Fasting",
                "Diabetes",
                149.0,
                "Checks fasting blood glucose level.",
                "8-10 hours fasting required.",
                "Same Day"
            ),
            TestItem(
                3,
                "HbA1c",
                "Diabetes",
                499.0,
                "Average blood sugar for last 3 months.",
                "No fasting needed.",
                "24 Hours"
            ),
            TestItem(
                4,
                "Thyroid Profile (T3, T4, TSH)",
                "Thyroid",
                699.0,
                "Measures thyroid hormone levels.",
                "No fasting needed.",
                "24 Hours"
            ),
            TestItem(
                5,
                "Vitamin D Test",
                "Vitamin",
                899.0,
                "Measures vitamin D levels in body.",
                "No special preparation required.",
                "24-48 Hours"
            ),
            TestItem(
                6,
                "Liver Function Test",
                "Liver",
                799.0,
                "Assesses liver enzymes and proteins.",
                "4-6 hours fasting preferred.",
                "24 Hours"
            ),
            TestItem(
                7,
                "Kidney Function Test",
                "Kidney",
                749.0,
                "Checks kidney health with urea and creatinine.",
                "No special preparation required.",
                "24 Hours"
            ),
            TestItem(
                8,
                "Lipid Profile",
                "Heart",
                599.0,
                "Measures cholesterol and triglycerides.",
                "10-12 hours fasting preferred.",
                "Same Day"
            )
        )
    }

    fun getBookings(): List<Booking> {
        return listOf(
            Booking(1, "Arun Sonkar", "CBC, Thyroid Profile", 998.0, "Confirmed", "12 Apr 2026"),
            Booking(2, "Arun Sonkar", "Vitamin D Test", 899.0, "Sample Collected", "10 Apr 2026")
        )
    }
}