package com.rudhy.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HlAdapter(private val hlList: List<ItemHl>) :
    RecyclerView.Adapter<HlAdapter.HlViewHolder>() {

    inner class HlViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgHlProfile: ImageView = itemView.findViewById(R.id.imgHlProfile)
        val tvHlUsername: TextView = itemView.findViewById(R.id.tvHlUsername)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HlViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.hl_item, parent, false)
        return HlViewHolder(view)
    }

    override fun onBindViewHolder(holder: HlViewHolder, position: Int) {
        val item = hlList[position]
        holder.imgHlProfile.setImageResource(item.profileImage)
        holder.tvHlUsername.text = item.username
    }

    override fun getItemCount(): Int = hlList.size
}