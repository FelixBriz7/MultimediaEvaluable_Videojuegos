package com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.views

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.evaluable.multimediaevaluable_videojuego.databinding.FragmentVideojuegosBinding
import com.evaluable.multimediaevaluable_videojuego.ui.videojuegos.controller.Controller

/*
Fragmento con el listado vertical de videojuegos.
La metemos dentro del MainActivity y mas adelante
(con el menu o Navigation) la podremos cambiar por otra sin tocar el Activity
 */

class VideojuegosFragment : Fragment() {

    lateinit var binding: FragmentVideojuegosBinding;

    lateinit var controller: Controller;



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentVideojuegosBinding.inflate(inflater, container, false);
        return binding.root;
    }

    //onViewCreated se llama cuando la vista ya existe, asi que aqui ya podemos montar todo

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState);
        initRecyclerView();

        //Creamos el Controller pasandole este fragmento (this) y le pedimos que ponga el adaptador
        controller = Controller(this);
        controller.setAdapter();

        //Boton "+": le pedimos al Controller que abra el dialogo de nuevo videojuego
        binding.fabVideojuegosAdd.setOnClickListener {
            controller.addVideojuego();
        };
    }




    private fun initRecyclerView() {
        binding.recyclerViewVideojuegos.layoutManager = LinearLayoutManager(requireContext());
    }
}