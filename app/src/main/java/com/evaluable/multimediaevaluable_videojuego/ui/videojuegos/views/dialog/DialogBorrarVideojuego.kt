package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

/*
Este es el dialogo de confirmacion antes de borrar, es decir, el tipico "¿Estas seguro?"
que evita que borremos un juego por un dedazo.

Recibe tres cosas:
 - posicion: que juego de la lista queremos borrar
 - nombre: para enseñarlo en el mensaje
 - onBorrarConfirmado: la funcion que llamamos si el usuario dice que si
 */

class DialogBorrarVideojuego(
    val posicion: Int,
    val nombre: String,
    val onBorrarConfirmado: (Int) -> Unit
) : DialogFragment() {


    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val builder = AlertDialog.Builder(requireContext());

        builder.setTitle("Borrar videojuego")
            .setMessage("¿Seguro que quieres borrar $nombre?")

            //Boton "Si": avisamos hacia fuera (al Controller) para que lo borre
            .setPositiveButton("Si") { dialog, id ->
                onBorrarConfirmado(posicion);
            }

            //Boton "No": cerramos el dialogo y no pasa nada
            .setNegativeButton("No") { dialog, id ->
                dialog.dismiss();
            };

        return builder.create();
    }
}