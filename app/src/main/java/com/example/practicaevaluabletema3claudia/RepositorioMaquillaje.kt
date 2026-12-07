package com.example.practicaevaluabletema3claudia

import com.example.practicaevaluabletema3claudia.R


/*Repositorio en memoria
* Al ser un object solo va a existir una instancia y
* los 2 fragmentos que vamos a tener van a trabajar
* con los mismos datos*/
object RepositorioMaquillaje {
    //Fotos que se usan en las cardview que se creen nuevas
    private val fotoPorDefecto = R.drawable.foto_defecto

    //Lista que se va a mostrar en el fragment horizontal
    private val tipos = listOf("Labios", "Ojos", "Rostro", "Uñas", "Cejas", "Pestañas")

    //Lista que se va a mostrar en el fragment vertical con el CRUD
    private val maquillajes = mutableListOf(
        Maquillaje("Labial rojo mate", "Labios", R.drawable.labial_rojo),
        Maquillaje("Gloss brillante", "Labios", R.drawable.gloss),
        Maquillaje("Perfilador de labios", "Labios", R.drawable.perfilador_labios),
        Maquillaje("Paleta de sombras", "Ojos", R.drawable.paleta_sombras),
        Maquillaje("Colorete rosa", "Rostro", R.drawable.colorete),
        Maquillaje("Iluminador", "Rostro", R.drawable.iluminador),
        Maquillaje("Corrector de ojeras", "Rostro", R.drawable.corrector)
    )

    //Devolvemos la lista de los tipos entera
    fun obtenerTipos(): List<String> = tipos

    //Devolvemos la propia lista para que el adaptador y el repositorio compartan los datos
    fun obtenerTodos(): MutableList<Maquillaje> = maquillajes

    fun obtener(posicion: Int): Maquillaje = maquillajes[posicion]

    //Esto es para añadir un nuevo maquillaje
    fun agregar(nombre: String, tipo: String) {
        maquillajes.add(Maquillaje(nombre, tipo, fotoPorDefecto))
    }

    //Esto modifica el elemento de la posición indicada
    fun editar(posicion: Int, nombre: String, tipo: String) {
        maquillajes[posicion].nombre = nombre
        maquillajes[posicion].tipo = tipo
    }

    //Esti elimina el elemento de la posición indicada
    fun eliminar(posicion: Int) {
        maquillajes.removeAt(posicion)
    }

}