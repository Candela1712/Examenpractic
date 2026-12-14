package com.example.examenpractic
import androidx.recyclerview.widget.RecyclerView
import android.view.View
import androidx.core.content.ContextCompat

class TascaViewHolder(private val binding: ItemTasquesBinding) :
    RecyclerView.ViewHolder(binding.root) {
    fun bind(tasca: Tasca, listener: OnTasquesClickListener) {
        val root = binding.root
        binding.nom.text = tasca.nom
        binding.categoria.text = tasca.categoria
        binding.data.text = tasca.data
        binding.estat.setTextColor(ContextCompat.getColor(
            root.context,
            if (tasca.estat == Estat.NoComencada){
                R.color.no_començada
            } else if (tasca.estat == Estat.EnCurs){
                R.color.en_curs
            }else{
                R.color.finalitzada
            }
        ))
        root.setOnClickListener { listener.onTasquesClick(tasca) }
    }
}