package com.example.practicaevaluabletema3claudia

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.practicaevaluabletema3claudia.databinding.FragmentoVerticalBinding


class FragmentoVertical : Fragment() {

    //Variables para gestionar el diseño y que no den errores de memoria
    //El binding del fragmento y va a ser nulo cuando la vista no exista
    private var _binding: FragmentoVerticalBinding? = null
    private val binding get() = _binding!!

    //El adaptador se encarga de dibujar los datos de la lista
    private lateinit var adaptador: AdaptadorMaquillaje

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //Cargamos el diseño de este fragmento
        _binding = FragmentoVerticalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //Creamos el adaptador con la lista del repositorio y le decimos qué hacer
        //cuando se pulse editar o eliminar en una cardview
        adaptador = AdaptadorMaquillaje(
            RepositorioMaquillaje.obtenerTodos(),
            { posicion -> editarMaquillaje(posicion) },
            { posicion -> eliminarMaquillaje(posicion) }
        )

        //Configuramos la lista para que sea vertical y le asignamos su adaptador
        binding.recyclerVertical.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerVertical.adapter = adaptador

        //Para añadir algun producto de maquilla abrimos el diálogo vacío que crea nuevo maquillaje
        binding.btnAnadir.setOnClickListener {
            anadirMaquillaje()
        }
    }

    //Para añadir mostramos el diálogo sin datos, al guardar esos datos los añadimos en el repositorio y avisamos al adaptador
    private fun anadirMaquillaje() {
        val dialogo = DialogoMaquillaje.nuevo(null, null)
        dialogo.alGuardar = { nombre, tipo ->
            RepositorioMaquillaje.agregar(nombre, tipo)
            adaptador.notifyItemInserted(RepositorioMaquillaje.obtenerTodos().size - 1)
        }
        dialogo.show(childFragmentManager, "alta")
    }

    //Para modificar reutilizamos el mismo diálogo pasándole los datos actuales del maquillaje
    //y una vez guardados actualiza ese elemento de la lista
    private fun editarMaquillaje(posicion: Int) {
        val maquillaje = RepositorioMaquillaje.obtener(posicion)
        val dialogo = DialogoMaquillaje.nuevo(maquillaje.nombre, maquillaje.tipo)
        dialogo.alGuardar = { nombre, tipo ->
            RepositorioMaquillaje.editar(posicion, nombre, tipo)
            adaptador.notifyItemChanged(posicion)
        }
        dialogo.show(childFragmentManager, "edicion")
    }

    //Para eliminar un producto pedimos confirmación con un diálogo y si se aceptapues eliminamos
    //el producto tanto de la lista como del repositorio
    private fun eliminarMaquillaje(posicion: Int) {
        val maquillaje = RepositorioMaquillaje.obtener(posicion)
        val dialogo = DialogoEliminar.nuevo(maquillaje.nombre)
        dialogo.alConfirmar = {
            RepositorioMaquillaje.eliminar(posicion)
            adaptador.notifyItemRemoved(posicion)
        }
        dialogo.show(childFragmentManager, "eliminar")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}