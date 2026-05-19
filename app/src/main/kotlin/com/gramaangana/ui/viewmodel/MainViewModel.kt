package com.gramaangana.ui.viewmodel

import androidx.lifecycle.*
import com.gramaangana.data.model.Booking
import com.gramaangana.data.model.Donation
import com.gramaangana.data.repository.MainRepository
import kotlinx.coroutines.launch

class MainViewModel(private val repository: MainRepository) : ViewModel() {

    val approvedBookings = repository.approvedBookings.asLiveData()
    val pendingBookings = repository.pendingBookings.asLiveData()
    val allDonations = repository.allDonations.asLiveData()
    
    private val _totalDonated = MutableLiveData<Double>()
    val totalDonated: LiveData<Double> = _totalDonated

    init {
        refreshTotalDonated()
    }

    fun refreshTotalDonated() {
        viewModelScope.launch {
            _totalDonated.value = repository.getTotalDonated()
        }
    }

    fun requestBooking(date: Long, userId: String) {
        viewModelScope.launch {
            repository.insertBooking(Booking(date = date, userId = userId, status = "PENDING"))
        }
    }

    fun updateBookingStatus(booking: Booking, status: String) {
        viewModelScope.launch {
            repository.updateBooking(booking.copy(status = status))
        }
    }

    fun addDonation(name: String, amount: Double) {
        viewModelScope.launch {
            repository.insertDonation(Donation(donorName = name, amount = amount, date = System.currentTimeMillis()))
            refreshTotalDonated()
        }
    }

    // Initialize with some dummy donations if empty
    fun seedData() {
        viewModelScope.launch {
            val total = repository.getTotalDonated()
            if (total == 0.0) {
                repository.insertDonation(Donation(donorName = "Ramesh Kumar", amount = 5000.0, date = System.currentTimeMillis()))
                repository.insertDonation(Donation(donorName = "Suresh Singh", amount = 10000.0, date = System.currentTimeMillis() - 86400000))
                repository.insertDonation(Donation(donorName = "Amit Patel", amount = 25000.0, date = System.currentTimeMillis() - 172800000))
                refreshTotalDonated()
            }
        }
    }
}

class MainViewModelFactory(private val repository: MainRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
