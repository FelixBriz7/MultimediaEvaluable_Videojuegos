package com.evaluable.multimediaevaluable_videojuego.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.evaluable.multimediaevaluable_videojuego.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    //Componentes con ViewBinding
    private lateinit var loginBinding: ActivityLoginBinding;

    /*
    Constantes con el usuario y la contraseña correctos.
    El profesor dice que de momento los datos del login pueden ir en la misma clase,
    mas adelante (version 1.3) iran a Firebase
     */

    private val MYUSER = "admin";
    private val MYPASS = "1234";

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos las vistas
        loginBinding = ActivityLoginBinding.inflate(layoutInflater);
        setContentView(loginBinding.root);

        //Boton Validar: solo llama a iniciarLogin, que es quien hace todo el trabajo

        loginBinding.buttonLoginValidar.setOnClickListener {
            iniciarLogin();
        }
    }

    /*
    iniciarLogin es como el portero de una discoteca: recoge lo que ha escrito el usuario,
    le pregunta a estaLogeado si puede pasar y dependiendo de la respuesta le deja entrar o no
     */

    private fun iniciarLogin() {

        //Guardamos lo escrito quitando los espacios del principio y del final con trim
        val usuario = loginBinding.editTextLoginUsuario.text.toString().trim();
        val password = loginBinding.editTextLoginPassword.text.toString().trim();

        if (estaLogeado(usuario, password)) {

            //Validacion correcta: Intent explicito hacia MainActivity y le pasamos el usuario
            val intent = Intent(this, MainActivity::class.java);
            intent.putExtra("extra_usuario", usuario);

            //Con estos flags evitamos duplicar pantallas: si la Activity ya
            //estaba abierta se reutiliza en vez de crear otra encima
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);

        } else {

            //Validacion incorrecta: avisamos con un Toast y nos quedamos en el login
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
        }
    }

    /*
    estaLogeado es la "lista de invitados": compara lo escrito con MYUSER y MYPASS
    y devuelve true si coinciden los dos o false si alguno falla
     */

    private fun estaLogeado(usuario: String, password: String): Boolean {
        return usuario == MYUSER && password == MYPASS;
    }
}