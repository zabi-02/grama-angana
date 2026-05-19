package com.gramaangana.data.local

import androidx.room.*
import com.gramaangana.data.model.Booking
import com.gramaangana.data.model.Donation
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {
    @Query("SELECT * FROM bookings")
    fun getAllBookings(): Flow<List<Booking>>

    @Query("SELECT * FROM bookings WHERE status = 'APPROVED'")
    fun getApprovedBookings(): Flow<List<Booking>>

    @Query("SELECT * FROM bookings WHERE status = 'PENDING'")
    fun getPendingBookings(): Flow<List<Booking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: Booking)

    @Update
    suspend fun updateBooking(booking: Booking)

    @Delete
    suspend fun deleteBooking(booking: Booking)
}

@Dao
interface DonationDao {
    @Query("SELECT * FROM donations ORDER BY date DESC")
    fun getAllDonations(): Flow<List<Donation>>

    @Query("SELECT SUM(amount) FROM donations")
    suspend fun getTotalDonated(): Double?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDonation(donation: Donation)
}
