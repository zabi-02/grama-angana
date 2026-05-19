package com.gramaangana.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gramaangana.R
import com.gramaangana.data.model.Booking
import java.text.SimpleDateFormat
import java.util.*

class BookingRequestAdapter(
    private val onApprove: (Booking) -> Unit,
    private val onReject: (Booking) -> Unit
) : RecyclerView.Adapter<BookingRequestAdapter.ViewHolder>() {

    private var bookings = emptyList<Booking>()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val date: TextView = view.findViewById(R.id.tv_booking_date)
        val userRequested: TextView = view.findViewById(R.id.tv_user_requested)
        val btnApprove: Button = view.findViewById(R.id.btn_approve)
        val btnReject: Button = view.findViewById(R.id.btn_reject)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_booking_request, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val booking = bookings[position]
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.date.text = "Date: ${sdf.format(Date(booking.date))}"
        holder.userRequested.text = "Requested by: ${booking.userId}"
        
        holder.btnApprove.setOnClickListener { onApprove(booking) }
        holder.btnReject.setOnClickListener { onReject(booking) }
    }

    override fun getItemCount() = bookings.size

    fun setData(newBookings: List<Booking>) {
        this.bookings = newBookings
        notifyDataSetChanged()
    }
}
