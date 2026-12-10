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

        binding = ActivityMainBinding.inflate(layoutInflater);
        setContentView(binding.root);


        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            insets;
        }

        val usuario = intent.getStringExtra("extra_usuario");
        binding.textViewMainBienvenida.text = "Hola $usuario, estos son tus videojuegos";
    }
}