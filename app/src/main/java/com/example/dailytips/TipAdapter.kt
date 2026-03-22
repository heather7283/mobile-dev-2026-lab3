package com.example.dailytips

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tipsList: List<Tip>,
    private val onClick: (Tip) -> Unit
): RecyclerView.Adapter<TipAdapter.TipViewHolder>() {
    class TipViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val day = view.findViewById<TextView>(R.id.day)
        val title = view.findViewById<TextView>(R.id.title)
        val image = view.findViewById<ImageView>(R.id.image)
        val desc = view.findViewById<TextView>(R.id.shortDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tipsList[position]
        holder.day.text = holder.itemView.context.getString(R.string.day, tip.day)
        holder.image.setImageResource(tip.image)
        holder.title.setText(tip.title)
        holder.desc.setText(tip.shortDescription)

        holder.itemView.setOnClickListener {
            onClick(tip)
        }
    }

    override fun getItemCount(): Int {
        return tipsList.size
    }
}
