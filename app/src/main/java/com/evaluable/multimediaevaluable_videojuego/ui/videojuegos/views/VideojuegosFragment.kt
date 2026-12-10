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
Un fragmento es como una "pieza de lego" de pantalla: la metemos dentro del MainActivity
y mas adelante (con el menu o Navigation) la podremos cambiar por otra sin tocar el Activity
 */

class VideojuegosFragment : Fragment() {

    //Binding del fragmento, para acceder al RecyclerView sin findViewById
    lateinit var binding: FragmentVideojuegosBinding;

    //El Controller que va a manejar el listado
    lateinit var controller: Controller;

    /*
    onCreateView es donde inflamos la vista del fragmento,
    es decir, lo mismo que hace el setContentView en un Activity
     */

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
    }

    /*
    El LayoutManager decide COMO se colocan las tarjetas. LinearLayoutManager sin mas
    las pone una debajo de otra (vertical). Necesita el contexto, por eso requireContext()
     */

    private fun initRecyclerView() {
        binding.recyclerViewVideojuegos.layoutManager = LinearLayoutManager(requireContext());
    }
}