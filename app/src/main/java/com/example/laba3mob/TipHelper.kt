package com.example.laba3mob

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class TipHelper(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipHelper.TipViewHolder>() {

    inner class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDay: TextView = itemView.findViewById(R.id.Day)
        val tvTitle: TextView = itemView.findViewById(R.id.Title)
        val tvDescription: TextView = itemView.findViewById(R.id.Description)
        val ivImage: ImageView = itemView.findViewById(R.id.TipImage)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(tips[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]

        holder.tvDay.text = holder.itemView.context.getString(R.string.day_format, tip.day)
        holder.tvTitle.text = tip.title
        holder.tvDescription.text = tip.description
        holder.ivImage.setImageResource(tip.imageId)
    }

    override fun getItemCount(): Int = tips.size
}