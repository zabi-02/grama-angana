package com.gramaangana.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramaangana.data.local.AppDatabase
import com.gramaangana.data.repository.MainRepository
import com.gramaangana.databinding.FragmentAdminPanelBinding
import com.gramaangana.ui.adapter.BookingRequestAdapter
import com.gramaangana.ui.viewmodel.MainViewModel
import com.gramaangana.ui.viewmodel.MainViewModelFactory

class AdminPanelFragment : Fragment() {

    private var _binding: FragmentAdminPanelBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels {
        val database = AppDatabase.getDatabase(requireContext())
        MainViewModelFactory(MainRepository(database.bookingDao(), database.donationDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminPanelBinding.inflate(inflater, container, false)
        
        val adapter = BookingRequestAdapter(
            onApprove = { booking -> viewModel.updateBookingStatus(booking, "APPROVED") },
            onReject = { booking -> viewModel.updateBookingStatus(booking, "REJECTED") }
        )
        
        binding.rvBookingRequests.layoutManager = LinearLayoutManager(context)
        binding.rvBookingRequests.adapter = adapter

        viewModel.pendingBookings.observe(viewLifecycleOwner) { requests ->
            adapter.setData(requests)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
