package com.example.practicaevaluabletema3claudia

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

//Dialogo de confirmación para eliminar un elemento, en este caso, un producto de maquillaje
class DialogoEliminar : DialogFragment() {

    //Listener que se ejecuta cuando el usuario confirma la
    //opción de borrado para saber que hacer si se confirma este
    var alConfirmar: (() -> Unit)? = null

    //Para crear una nueva instancia del diálogo pasando el nombre del elemento
    //a eliminar a través de los argumentos
    companion object {
        fun nuevo(nombre: String): DialogoEliminar {
            val dialogo = DialogoEliminar()
            val argumentos = Bundle()
            argumentos.putString("nombre", nombre)
            dialogo.arguments = argumentos
            return dialogo
        }
    }

    //Devuelve el diálogo de alerta
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val nombre = arguments?.getString("nombre") ?: ""

        return AlertDialog.Builder(requireContext())
            .setTitle(R.string.titulo_dialogo_eliminar)
            .setMessage(getString(R.string.mensaje_eliminar, nombre))
            //Solo se ejecuta cuando el usuario confirma la eliminación
            .setPositiveButton(R.string.eliminar) { _, _ -> alConfirmar?.invoke() }
                //Esto cierra el diálogo sin hacer nada
            .setNegativeButton(R.string.cancelar, null)
            .create()
    }
}