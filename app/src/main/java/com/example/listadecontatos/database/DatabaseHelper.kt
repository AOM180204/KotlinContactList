package com.example.listadecontatos.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    "Contacts",
    null,
    1
){
    override fun onCreate(db: SQLiteDatabase?) {
        val sql="CREATE TABLE If NOT EXISTS Contacts(\n" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n" +
                "nome VARCHAR(200) not NULL,\n" +
                "num VARCHAR(20) NOT NULL\n" +
                ")"
        try {
            db?.execSQL(sql)
            Log.i("info_db", "Database criado com sucesso")
        }catch (e: Exception){
            Log.i("info_db", "Erro ao criar Database")
        }
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }
}