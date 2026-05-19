package com.gramaangana.data.repository

import com.gramaangana.data.local.BookingDao
import com.gramaangana.data.local.DonationDao
import com.gramaangana.data.model.Booking
import com.gramaangana.data.model.Donation
import kotlinx.coroutines.flow.Flow

class MainRepository(
    private val bookingDao: BookingDao,
    private val donationDao: DonationDao
) {
    val allBookings: Flow<List<Booking>> = bookingDao.getAllBookings()
    val approvedBookings: Flow<List<Booking>> = bookingDao.getApprovedBookings()
    val pendingBookings: Flow<List<Booking>> = bookingDao.getPendingBookings()
    val allDonations: Flow<List<Donation>> = donationDao.getAllDonations()

    suspend fun insertBooking(booking: Booking) = bookingDao.insertBooking(booking)
    suspend fun updateBooking(booking: Booking) = bookingDao.updateBooking(booking)
    suspend fun deleteBooking(booking: Booking) = bookingDao.deleteBooking(booking)
    
    suspend fun getTotalDonated(): Double = donationDao.getTotalDonated() ?: 0.0
    suspend fun insertDonation(donation: Donation) = donationDao.insertDonation(donation)
}
