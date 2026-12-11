package com.evaluable.multimediaevaluable_videojuego.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.evaluable.multimediaevaluable_videojuego.databinding.ActivityLoginBinding
import com.evaluable.multimediaevaluable_videojuego.ui.dialog.DialogRegistro

class LoginActivity : AppCompatActivity() {

    private lateinit var loginBinding: ActivityLoginBinding;

    /*
    Constantes con el usuario y la contraseña correctos.
    De momento los datos del login pueden ir en la misma clase,
    mas adelante (version 1.3) iran a Firebase
     */

    private val MYUSER = "admin";
    private val MYPASS = "1234";

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        loginBinding = ActivityLoginBinding.inflate(layoutInflater);
        setContentView(loginBinding.root);


        loginBinding.buttonLoginValidar.setOnClickListener {
            iniciarLogin();
        }

        //Boton de registro: abrimos el dialogo de registro
        loginBinding.buttonLoginRegistro.setOnClickListener {
            DialogRegistro().show(supportFragmentManager, "Registro");
        }
    }


    private fun iniciarLogin() {

        val usuario = loginBinding.editTextLoginUsuario.text.toString().trim();
        val password = loginBinding.editTextLoginPassword.text.toString().trim();

        if (estaLogeado(usuario, password)) {

            val intent = Intent(this, MainActivity::class.java);
            intent.putExtra("extra_usuario", usuario);

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);

        } else {

            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
        }
    }


    private fun estaLogeado(usuario: String, password: String): Boolean {
        return usuario == MYUSER && password == MYPASS;
    }
}