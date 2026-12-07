package com.example.practicaevaluabletema3claudia

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.practicaevaluabletema3claudia.databinding.FragmentoHorizontalBinding

class FragmentoHorizontal : Fragment() {

    //Variables para gestionar el diseño y que no den errores de memoria
    private var _binding: FragmentoHorizontalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //Cargamos el diseño visual que se asocia a este fragmento
        _binding = FragmentoHorizontalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //LinearLayoutManager con la orientacion en horizontal para que el listado se desplace hacia el lado
        binding.recyclerHorizontal.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        //Conectamos la lista con su adapter pasandole los tipos de maquillaje que obtenemos del repositorio
        binding.recyclerHorizontal.adapter = AdaptadorTipos(RepositorioMaquillaje.obtenerTipos())
    }

    //Liberamos el binding al destruir la vista para evitar tener fugas de memoria
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}