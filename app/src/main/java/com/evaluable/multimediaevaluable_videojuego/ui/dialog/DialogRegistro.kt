package com.evaluable.multimediaevaluable_videojuego.ui.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.evaluable.multimediaevaluable_videojuego.databinding.DialogRegistroBinding

/*
Este es el dialogo de registro que se abre desde el login.
De momento no guarda ningun usuario en ningun sitio, es decir, solo recoge los datos
y nos informa con un Toast. Mas adelante (version 1.3) el registro de verdad ira con Firebase.

Es un DialogFragment, igual que los dialogos de videojuegos, asi que lo que tenemos
que hacer es decirle en onCreateDialog como queremos que sea el dialogo
 */

class DialogRegistro : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val binding = DialogRegistroBinding.inflate(layoutInflater);

        //El Builder es el que va montando el dialogo paso a paso (titulo, vista y botones)
        val builder = AlertDialog.Builder(requireContext());

        builder.setTitle("Registro")

            //Aqui le decimos al dialogo que dentro muestre nuestro layout con los campos
            .setView(binding.root)

            //Boton "Registrarse": se ejecuta cuando el usuario lo pulsa
            .setPositiveButton("Registrarse") { dialog, id ->

                /*
                Recogemos lo que ha escrito el usuario en cada campo.
                toString() lo pasa a texto y trim() le quita los espacios del principio
                y del final, asi un campo con solo espacios cuenta como vacio
                 */
                val usuario = binding.editTextRegistroUsuario.text.toString().trim();
                val email = binding.editTextRegistroEmail.text.toString().trim();
                val password = binding.editTextRegistroPassword.text.toString().trim();

                //Si falta algun dato avisamos al usuario de que tiene que rellenarlo todo
                if (usuario.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(requireContext(), "Rellena todos los campos", Toast.LENGTH_SHORT).show();
                } else {

                    //Si esta todo relleno solo informamos, no guardamos nada
                    Toast.makeText(requireContext(), "Usuario $usuario registrado (solo informativo)", Toast.LENGTH_LONG).show();
                }
            }

            //Boton "Cancelar": cerramos el dialogo sin hacer nada
            .setNegativeButton("Cancelar") { dialog, id ->
                dialog.dismiss();
            };

        //Creamos el dialogo con todo lo que le hemos dicho y lo devolvemos para que se muestre
        return builder.create();
    }
}