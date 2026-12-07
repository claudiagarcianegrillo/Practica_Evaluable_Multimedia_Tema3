package com.example.practicaevaluabletema3claudia

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaevaluabletema3claudia.databinding.ItemMaquillajeBinding

/*Este es el adapter para el fragmento vertical
* Lo que gace es avisar al fragmento mediante los 2 listeners y el fragmento ya decide que hacer
* Se le pasan 3 parametros:
* - la lista con los maquillajes que se van a mostrar
* - alEditar que es la funcion que se ejecuta al pulsar el icono del lapiz
* - alEliminar que es la funcion que se ejecuta al pulsar el icono de la papelera*/
class AdaptadorMaquillaje(
    private val lista: MutableList<Maquillaje>,
    private val alEditar: (Int) -> Unit,
    private val alEliminar: (Int) -> Unit
) : RecyclerView.Adapter<AdaptadorMaquillaje.MaquillajeViewHolder>() {

    /*El ViewHolder se encarga de guardar las vistas de cada cardview
    gracias al binding y así no hay que buscarlas con findViewById cada
    vez que se dibuja un elemento*/
    class MaquillajeViewHolder(val binding: ItemMaquillajeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaquillajeViewHolder {
        val binding = ItemMaquillajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MaquillajeViewHolder(binding)
    }

    //Se llama a esta función para rellenar la vista con los datos
    //del maquillaje de la posición indicada
    override fun onBindViewHolder(holder: MaquillajeViewHolder, position: Int) {
        val maquillaje = lista[position]

        //Dibujamos los datos del maquillaje en la cardview
        holder.binding.imgMaquillaje.setImageResource(maquillaje.foto)
        holder.binding.textoNombre.text = maquillaje.nombre
        holder.binding.textoTipoMaquillaje.text = maquillaje.tipo

        //Usamos bindingAdapterPosition porque la posición puede cambiar tras eliminar algun elemento
        //Al pulsar el icono del lápiz avisamos al fragmento para que abra el diálogo de edición
        holder.binding.btnEditar.setOnClickListener {
            alEditar(holder.bindingAdapterPosition)
        }
        //Al pulsar el icono de la papelera, avisamos al fragmento para que
        //nos pida la confirmacion y elimine si aceptamos
        holder.binding.btnEliminar.setOnClickListener {
            alEliminar(holder.bindingAdapterPosition)
        }
    }

    //Esto es el numero de elementos que tiene que dibujar el RecyclerView
    override fun getItemCount(): Int = lista.size
}