package com.gramaangana.data.model

import androidx.room.*

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: Long, // timestamp
    val userId: String,
    val status: String // PENDING, APPROVED, REJECTED
)

@Entity(tableName = "donations")
data class Donation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val donorName: String,
    val amount: Double,
    val date: Long
)
