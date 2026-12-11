package com.evaluable.multimediaevaluable_videojuego.ui.plataformas.views

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.evaluable.multimediaevaluable_videojuego.data.DaoPlataformas
import com.evaluable.multimediaevaluable_videojuego.databinding.FragmentPlataformasBinding
import com.evaluable.multimediaevaluable_videojuego.ui.plataformas.adapter.AdapterPlataforma

//Fragmento con el listado horizontal de plataformas que ira arriba del todo

class PlataformasFragment : Fragment() {

    lateinit var binding: FragmentPlataformasBinding;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPlataformasBinding.inflate(inflater, container, false);
        return binding.root;
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState);

        //HORIZONTAL hace que las tarjetas vayan una al lado de otra en vez de una debajo de otra
        binding.recyclerViewPlataformas.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false);

        //Le pedimos las plataformas al DAO y se las damos al adaptador
        binding.recyclerViewPlataformas.adapter = AdapterPlataforma(DaoPlataformas.myDao.getPlataformas());
    }
}