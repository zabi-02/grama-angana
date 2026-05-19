package com.gramaangana.ui.booking

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CalendarView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.gramaangana.data.local.AppDatabase
import com.gramaangana.data.repository.MainRepository
import com.gramaangana.databinding.FragmentBookingBinding
import com.gramaangana.ui.viewmodel.MainViewModel
import com.gramaangana.ui.viewmodel.MainViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

class BookingFragment : Fragment() {

    private var _binding: FragmentBookingBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels {
        val database = AppDatabase.getDatabase(requireContext())
        MainViewModelFactory(MainRepository(database.bookingDao(), database.donationDao()))
    }

    private var selectedTimestamp: Long = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookingBinding.inflate(inflater, container, false)
        
        val calendarView: CalendarView = binding.calendarView
        
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth, 0, 0, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            selectedTimestamp = calendar.timeInMillis
            
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            binding.tvSelectedDate.text = "Selected Date: ${sdf.format(calendar.time)}"
            
            updateStatus(selectedTimestamp)
        }

        binding.btnBook.setOnClickListener {
            viewModel.requestBooking(selectedTimestamp, "User01")
            Toast.makeText(context, "Booking request sent!", Toast.LENGTH_SHORT).show()
            updateStatus(selectedTimestamp)
        }

        viewModel.approvedBookings.observe(viewLifecycleOwner) {
            updateStatus(selectedTimestamp)
        }

        viewModel.pendingBookings.observe(viewLifecycleOwner) {
            updateStatus(selectedTimestamp)
        }

        return binding.root
    }

    private fun updateStatus(timestamp: Long) {
        if (timestamp == 0L) return

        val approved = viewModel.approvedBookings.value?.any { it.date == timestamp } ?: false
        val pending = viewModel.pendingBookings.value?.any { it.date == timestamp } ?: false

        when {
            approved -> {
                binding.tvStatus.text = "Status: BOOKED"
                binding.tvStatus.setTextColor(Color.RED)
                binding.btnBook.isEnabled = false
            }
            pending -> {
                binding.tvStatus.text = "Status: PENDING APPROVAL"
                binding.tvStatus.setTextColor(Color.parseColor("#FFB300"))
                binding.btnBook.isEnabled = false
            }
            else -> {
                binding.tvStatus.text = "Status: AVAILABLE"
                binding.tvStatus.setTextColor(Color.parseColor("#43A047"))
                binding.btnBook.isEnabled = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
