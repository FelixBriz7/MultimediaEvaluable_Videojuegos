package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.evaluable.multimediaevaluable_videojuego.databinding.DialogVideojuegoBinding
import com.evaluable.multimediaevaluable_videojuego.domain.models.Videojuego

/*
Dialogo para crear o editar un videojuego. Usamos el mismo para las dos cosas:
 - Si videojuego es null, estamos creando uno nuevo y los campos salen vacios.
 - Si nos pasan un videojuego, estamos editando y rellenamos los campos con sus datos.
onAceptar es la funcion que llamamos con el videojuego ya rellenado
 */

class DialogVideojuego(
    val videojuego: Videojuego?,
    val onAceptar: (Videojuego) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val binding = DialogVideojuegoBinding.inflate(layoutInflater);

        //Si estamos editando, rellenamos los campos con los datos que ya tenia
        if (videojuego != null) {
            binding.editTextDialogNombre.setText(videojuego.nombre);
            binding.editTextDialogPlataforma.setText(videojuego.plataforma);
            binding.editTextDialogGenero.setText(videojuego.genero);
            binding.editTextDialogAnio.setText(videojuego.anio.toString());
            binding.editTextDialogImagen.setText(videojuego.imagen);
        }

        //El titulo cambia segun si creamos o editamos
        val titulo = if (videojuego == null) "Nuevo videojuego" else "Editar videojuego";

        val builder = AlertDialog.Builder(requireContext());

        builder.setTitle(titulo)
            .setView(binding.root)

            .setPositiveButton("Aceptar") { dialog, id ->

                //Recogemos lo que ha escrito el usuario
                val nombre = binding.editTextDialogNombre.text.toString().trim();
                val plataforma = binding.editTextDialogPlataforma.text.toString().trim();
                val genero = binding.editTextDialogGenero.text.toString().trim();
                val imagen = binding.editTextDialogImagen.text.toString().trim();

                //toIntOrNull devuelve null si el año no es un numero
                val anio = binding.editTextDialogAnio.text.toString().toIntOrNull();

                //Si falta algun dato obligatorio avisamos y no guardamos nada
                if (nombre.isEmpty() || plataforma.isEmpty() || genero.isEmpty() || anio == null) {
                    Toast.makeText(requireContext(), "Rellena nombre, plataforma, genero y año", Toast.LENGTH_SHORT).show();
                } else {
                    onAceptar(Videojuego(nombre, plataforma, genero, anio, imagen));
                }
            }

            .setNegativeButton("Cancelar") { dialog, id ->
                dialog.dismiss();
            };

        return builder.create();
    }
}