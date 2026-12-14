package com.example.examenpractic
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examenpractic.databinding.ItemTasquesBinding

fun interface OnTasquesClickListener {
    fun onTasquesClick(tasca: Tasca)
}
class TasquesAdapter : RecyclerView.Adapter<TascaViewHolder>() {
    private var tasques = listOf<Tasca>()

    fun setTasques(novesTasques: List<Tasca>) {
        tasques = novesTasques
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TascaViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemTasquesBinding.inflate(inflater, parent, false)
        return TascaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TascaViewHolder, position: Int) {
        holder.renderitza(tasques[position])
    }
}