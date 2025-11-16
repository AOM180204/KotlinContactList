package com.example.listadecontatos.database

import android.content.ContentValues
import android.content.Context
import android.util.Log
import com.example.listadecontatos.model.Contato

class ContatoDao(context: Context) : iContato {
    val write= DatabaseHelper(context).writableDatabase
    val read= DatabaseHelper(context).readableDatabase

    override fun save(cont: Contato): Boolean {
        val content= ContentValues()
        content.put("nome", cont.Nome)
        content.put("num", cont.Num)
        try {
            write.insert("Contacts", null, content)
            Log.i("info_db", "Registro inserido com sucesso")
        }catch (e: Exception){
            Log.i("info_db", "Erro ao inserir na Database")
            return false
        }
        return true
    }

    override fun delete(id: Int): Boolean {
        val idCont = arrayOf(id.toString())
        try {
            write.delete("Contacts", "id = ?", idCont)
            Log.i("info_db", "Registro removido com sucesso")
        }catch (e: Exception){
            Log.i("info_db", "Erro ao remover na Database")
            return false
        }
        return true
    }

    override fun edit(cont: Contato): Boolean {
        val nome = cont.Nome
        val num = cont.Num

        val idCont = arrayOf(cont.id.toString())
        val content= ContentValues()
        content.put("nome", cont.Nome)
        content.put("num", cont.Num)

        try {
            write.update("Contacts", content, "id = ?", idCont)
            Log.i("info_db", "Registro atualizado com sucesso")
        }catch (e: Exception){
            Log.i("info_db", "Erro ao atualizar na Database")
            return false
        }
        return true
    }

    override fun list(): List<Contato> {
        val list= mutableListOf<Contato>()
        val sqlSelect="SELECT * FROM CONTACTS"
        val cursor=read.rawQuery(sqlSelect, null)
        while(cursor.moveToNext()){
            val id=cursor.getInt(cursor.getColumnIndexOrThrow("id"))
            val nome=cursor.getString(cursor.getColumnIndexOrThrow("nome"))
            val num=cursor.getString(cursor.getColumnIndexOrThrow("num"))
            val cont=Contato(id, nome, num)
            list.add(cont)
        }
        return list
    }
}