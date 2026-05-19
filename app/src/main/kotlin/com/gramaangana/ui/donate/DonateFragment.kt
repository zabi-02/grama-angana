package com.gramaangana.ui.donate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramaangana.data.local.AppDatabase
import com.gramaangana.data.repository.MainRepository
import com.gramaangana.databinding.FragmentDonateBinding
import com.gramaangana.ui.adapter.DonationAdapter
import com.gramaangana.ui.viewmodel.MainViewModel
import com.gramaangana.ui.viewmodel.MainViewModelFactory

class DonateFragment : Fragment() {

    private var _binding: FragmentDonateBinding? = null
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
        _binding = FragmentDonateBinding.inflate(inflater, container, false)
        
        val adapter = DonationAdapter()
        binding.rvDonations.layoutManager = LinearLayoutManager(context)
        binding.rvDonations.adapter = adapter

        viewModel.allDonations.observe(viewLifecycleOwner) { donations ->
            adapter.setData(donations)
        }

        viewModel.totalDonated.observe(viewLifecycleOwner) { total ->
            val target = 100000.0
            val progress = ((total / target) * 100).toInt()
            binding.donationProgress.progress = if (progress > 100) 100 else progress
            binding.tvDonationAmount.text = "Collected: ₹$total / ₹$target"
        }

        viewModel.seedData()

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
