package com.evaluable.multimediaevaluable_videojuego.data

import com.evaluable.multimediaevaluable_videojuego.domain.interfaces.InterfaceDaoPlataformas
import com.evaluable.multimediaevaluable_videojuego.domain.models.Plataforma

/*
DAO de las plataformas. Funciona igual que DaoVideojuegos (un solo DAO en toda la app),
pero aqui solo necesitamos leer, asi que solo tiene getPlataformas
 */

class DaoPlataformas private constructor() : InterfaceDaoPlataformas {

    companion object {
        val myDao: DaoPlataformas by lazy {
            DaoPlataformas();
        }
    }

    //Devuelve la lista de plataformas del Repository
    override fun getPlataformas(): List<Plataforma> = Repository.listaPlataformas;
}