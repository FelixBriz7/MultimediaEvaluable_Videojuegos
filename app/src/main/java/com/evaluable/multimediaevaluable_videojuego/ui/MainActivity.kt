package com.evaluable.multimediaevaluable_videojuego.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.evaluable.multimediaevaluable_videojuego.databinding.ActivityMainBinding

/*
Activity principal de la app. Ella no pinta la lista, solo es la "caja"
donde va metido el fragmento de videojuegos
 */

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inflamos las vistas con ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater);
        setContentView(binding.root);

        /*
        En los Android nuevos la app se dibuja de borde a borde, es decir, por debajo de la
        barra de arriba (hora, bateria...). Con esto dejamos un margen del tamaño de esas barras
        para que no nos tapen nada (es lo mismo que hace el profesor en su MainActivity)
         */

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            insets;
        }

        //Recogemos el usuario que nos manda el Login y le damos la bienvenida
        val usuario = intent.getStringExtra("extra_usuario");
        binding.textViewMainBienvenida.text = "Hola $usuario, estos son tus videojuegos";
    }
}