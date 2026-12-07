package com.example.practicaevaluabletema3claudia

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.practicaevaluabletema3claudia.databinding.DialogMaquillajeBinding

//DialogFragment reutilizado para añadir y editar un producto
//sSi le pasamos nombre y tipo editará, si están vacios añadirá
class DialogoMaquillaje : DialogFragment() {

    //Variable para acceder a los elementos visuales más fácil
    private lateinit var binding: DialogMaquillajeBinding

    //Avisamos a la pantalla principal cuando el usuario pulsa en guardar, devolviendo un nombre y tipo seleccionado
    var alGuardar: ((String, String) -> Unit)? = null

    companion object {
        //Creamos el diálogo y le pasamos los datos mediante un Bundle
        fun nuevo(nombre: String?, tipo: String?): DialogoMaquillaje {
            val dialogo = DialogoMaquillaje()
            val argumentos = Bundle()
            argumentos.putString("nombre", nombre)
            argumentos.putString("tipo", tipo)
            dialogo.arguments = argumentos
            return dialogo
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        //Inflamos el diseño de la ventana
        binding = DialogMaquillajeBinding.inflate(layoutInflater)

        //Buscamos la lista de los tipos de maquillaje que hay y la metemos en el desplegable
        val tipos = RepositorioMaquillaje.obtenerTipos()
        val adaptadorTipos = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            tipos
        )
        adaptadorTipos.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTipo.adapter = adaptadorTipos

        //Comprobamos que si se pasó un nombre y un tipo
        val nombre = arguments?.getString("nombre")
        val tipo = arguments?.getString("tipo")
        val esEdicion = nombre != null

        //Si estamos editando, rellenamos el cuadro de texto y seleccionamos su tipo
        if (esEdicion) {
            binding.editNombre.setText(nombre)
            val posicionTipo = tipos.indexOf(tipo)
            if (posicionTipo >= 0) {
                binding.spinnerTipo.setSelection(posicionTipo)
            }
        }

        //Cambiamos el titulo de la ventana depende si estamos editando o añadiendo
        val titulo = if (esEdicion) R.string.titulo_dialogo_edicion else R.string.titulo_dialogo_alta

        //Cerramos el dialogo con los botones
        return AlertDialog.Builder(requireContext())
            .setTitle(titulo)
            .setView(binding.root)
            .setPositiveButton(R.string.guardar, null)
            .setNegativeButton(R.string.cancelar, null)
            .create()
    }

    override fun onStart() {
        super.onStart()
        val dialogo = dialog as AlertDialog

        //Configuramos el botón de guardar para comprobar que todo esta correcto
        dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val nombre = binding.editNombre.text.toString().trim()
            val tipo = binding.spinnerTipo.selectedItem.toString()

            //Si se deja el nombre en blanco, se le avisa con un mensaje y no se cierra el dialogo
            if (nombre.isEmpty() || tipo.isEmpty()) {
                Toast.makeText(requireContext(), R.string.campos_vacios, Toast.LENGTH_SHORT).show()
            } else {
                //Si todo esta bien, se envian los datos y cerramos el dialogo
                alGuardar?.invoke(nombre, tipo)
                dismiss()
            }
        }
    }
}