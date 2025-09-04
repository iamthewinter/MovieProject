package com.example.movieproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movieproject.databinding.ItemMovieposterBinding

class MovieAdapter : RecyclerView.Adapter<MovieAdapter.MoviewViewHolder>() {

//    private val movieList = arrayListOf<>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MoviewViewHolder {
        val view = ItemMovieposterBinding.inflate(LayoutInflater.from(parent.context), parent, false )
        return MoviewViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MoviewViewHolder,
        position: Int
    ) {
       holder.itemMovieposterBinding
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    class MoviewViewHolder(val itemMovieposterBinding : ItemMovieposterBinding):
        RecyclerView.ViewHolder(itemMovieposterBinding.root)
}