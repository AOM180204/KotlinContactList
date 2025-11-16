package com.example.listadecontatos.view

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.listadecontatos.R
import com.example.listadecontatos.adapter.ContatoAdapter
import com.example.listadecontatos.model.Contato
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.listadecontatos.database.ContatoDao

class MainActivity : AppCompatActivity() {
    private lateinit var btnAdd : FloatingActionButton
    private lateinit var rvList: RecyclerView

    private var contAdapter : ContatoAdapter? = null

    fun goToAddCont(cont : Contato? = null){
        val intent= Intent(this, CadastroActivity::class.java)
        if(cont!=null){
            intent.putExtra("id",cont.id)
            intent.putExtra("nome",cont.Nome)
            intent.putExtra("numero",cont.Num)

        }
        startActivity(intent)
    }

    fun UpdateList() {
        val list= ContatoDao(this).list()
        contAdapter?.SetContList(list)
        list.forEach {
            Log.i("info_db", "Id: ${it.id} - Nome: ${it.Nome} - Num: ${it.Num}")
        }
    }

    fun confirmDelete(id:Int){
        val alertBuilder = AlertDialog.Builder(this)
        alertBuilder.setTitle("Cofirmar exclusão?")
        alertBuilder.setMessage("Deseja realmente deletar eses contato?")
        alertBuilder.setPositiveButton("Sim"){_,_->
            val contatoDao = ContatoDao(this)
            if(contatoDao.delete(id)){
                UpdateList()
            }
        }

        alertBuilder.setNegativeButton("Não"){_,_->
        }

        alertBuilder.create().show()

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rvList= findViewById(R.id.recyclerView)
        contAdapter = ContatoAdapter()

        UpdateList()


        rvList.layoutManager= LinearLayoutManager(this)
        rvList.adapter = contAdapter


        btnAdd = findViewById(R.id.add_button)
        btnAdd.setOnClickListener {
            goToAddCont()
        }

        contAdapter?.setOnDeleteClick { cont->
            confirmDelete(cont.id)

        }

        contAdapter?.setOnUpdateClick { cont->
            goToAddCont(cont)

        }
    }

    override fun onStart(){
        super.onStart()

        UpdateList()

    }


}