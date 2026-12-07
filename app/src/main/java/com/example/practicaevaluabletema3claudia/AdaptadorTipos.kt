package com.example.practicaevaluabletema3claudia

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaevaluabletema3claudia.databinding.ItemTipoBinding

//Adaptador del fragmento horizontal, el que recibe la lista de tipos de maquillaje
class AdaptadorTipos(private val lista: List<String>) :
    RecyclerView.Adapter<AdaptadorTipos.TipoViewHolder>() {

    //El ViewHolder se encarga de guardar las vistas de cada elemento gracias al binding
    class TipoViewHolder(val binding: ItemTipoBinding) : RecyclerView.ViewHolder(binding.root)

    //Creamos la vista de cada elemento
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipoViewHolder {
        val binding = ItemTipoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TipoViewHolder(binding)
    }

    //Rellenamos la vista con los datos de la posición indicada
    override fun onBindViewHolder(holder: TipoViewHolder, position: Int) {
        holder.binding.textoTipo.text = lista[position]
    }

    //Esto es el numero de elementos que se tienen que dibujar en el RecycleView
    //es decir, uno por cada tipo
    override fun getItemCount(): Int = lista.size
}