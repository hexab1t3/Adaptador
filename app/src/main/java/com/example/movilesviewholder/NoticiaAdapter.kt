package com.example.movilesviewholder

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.movilesviewholder.databinding.ItemListBinding

class NoticiaAdapter(private val noticias: List<Noticia>,
                     val onNoticiaClicked: (Noticia) -> Unit) : RecyclerView.Adapter<NoticiaHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemListBinding.inflate(layoutInflater, parent, false)
        return NoticiaHolder(binding)
    }

    override fun onBindViewHolder(holder: NoticiaHolder, position: Int) {
        val noticia = noticias[position]
        holder.binding.tvwTitle.text = noticia.title
        holder.binding.tvwDescription.text = noticia.description

        holder.binding.root.setOnClickListener{onNoticiaClicked(noticia)}
    }

    override fun getItemCount(): Int = noticias.size
}
