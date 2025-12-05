package com.example.cardgame

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.cardgame.databinding.ImagesBinding

class CardAdapter(private val cardCount: Int = 13) :
    RecyclerView.Adapter<CardAdapter.CardViewHolder>() {

    inner class CardViewHolder(val binding: ImagesBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ImagesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.binding.cardBack.setImageResource(R.drawable.cardplaying) // back side
        holder.binding.cardBack.alpha = 1f //1f means fully visible
    }

    override fun getItemCount() = cardCount
}