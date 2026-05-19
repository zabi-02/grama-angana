package com.gramaangana.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gramaangana.R
import com.gramaangana.data.model.Donation
import java.text.SimpleDateFormat
import java.util.*

class DonationAdapter : RecyclerView.Adapter<DonationAdapter.ViewHolder>() {

    private var donations = emptyList<Donation>()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val donorName: TextView = view.findViewById(R.id.tv_donor_name)
        val donationDate: TextView = view.findViewById(R.id.tv_donation_date)
        val amount: TextView = view.findViewById(R.id.tv_amount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_donation, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val donation = donations[position]
        holder.donorName.text = donation.donorName
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.donationDate.text = "Date: ${sdf.format(Date(donation.date))}"
        holder.amount.text = "₹${donation.amount}"
    }

    override fun getItemCount() = donations.size

    fun setData(newDonations: List<Donation>) {
        this.donations = newDonations
        notifyDataSetChanged()
    }
}
