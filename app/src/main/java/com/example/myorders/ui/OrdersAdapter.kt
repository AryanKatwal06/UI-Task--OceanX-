package com.example.myorders.ui

import android.view.MotionEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myorders.R
import com.google.android.material.card.MaterialCardView

class OrdersAdapter(private val items: List<Order>) : RecyclerView.Adapter<OrdersAdapter.VH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_order, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.subtitle.text = item.subtitle
        holder.pickup.text = item.pickup
        holder.drop.text = item.drop
        holder.price.text = item.price
        holder.cancelBadge.visibility = if (item.cancelled) View.VISIBLE else View.GONE

        bindPressFeedback(holder.root)
        bindPressFeedback(holder.btnInvoice)
        bindPressFeedback(holder.btnBook)
    }

    override fun getItemCount(): Int = items.size

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val root: MaterialCardView = view.findViewById(R.id.cardRoot)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val subtitle: TextView = view.findViewById(R.id.tvSubtitle)
        val pickup: TextView = view.findViewById(R.id.tvPickup)
        val drop: TextView = view.findViewById(R.id.tvDrop)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val cancelBadge: TextView = view.findViewById(R.id.tvCancelled)
        val btnInvoice: TextView = view.findViewById(R.id.btnInvoice)
        val btnBook: TextView = view.findViewById(R.id.btnBook)
    }

    private fun bindPressFeedback(view: View) {
        view.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> v.animate().scaleX(0.98f).scaleY(0.98f).setDuration(90).start()
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> v.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
            }
            false
        }
    }
}
