package com.example.listadecontatos.database

import com.example.listadecontatos.model.Contato

interface iContato {
    fun save(cont: Contato) : Boolean
    fun delete(id: Int) : Boolean
    fun edit(cont: Contato) : Boolean
    fun list() : List<Contato>
}