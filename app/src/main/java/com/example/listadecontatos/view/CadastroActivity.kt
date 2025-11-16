package com.example.listadecontatos.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.listadecontatos.R
import com.example.listadecontatos.adapter.ContatoAdapter
import com.example.listadecontatos.model.Contato
import com.example.listadecontatos.database.ContatoDao

class CadastroActivity : AppCompatActivity() {
    private lateinit var btnAddCont : Button

    private lateinit var btnCancel : Button
    private lateinit var editContNome: EditText
    private lateinit var editContNum: EditText

    fun saveCont(contInputNome: String, contInputNum: String){
        val newCont= Contato(-1, contInputNome, contInputNum)
        val contDao= ContatoDao(this)
        if(contDao.save(newCont)){
            Toast.makeText(this, "Inserido com sucesso", Toast.LENGTH_SHORT).show()
            finish()
        }
        else{
            Toast.makeText(this, "Erro ao inserir", Toast.LENGTH_SHORT).show()
        }

    }

    fun editCont(id : Int){
        val cont = Contato(id, editContNome.text.toString(), editContNum.text.toString())
        val contDAO = ContatoDao(this)
        if(contDAO.edit(cont)){
            Toast.makeText(this, "Contato atualizada com sucesso", Toast.LENGTH_SHORT).show()
            val contList = contDAO.list()
            val contAdapter= ContatoAdapter()
            contAdapter.SetContList(contList)
            finish()
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnAddCont= findViewById(R.id.buttonCadastro)
        btnCancel= findViewById(R.id.cancelButton)
        editContNome= findViewById(R.id.editNome)
        editContNum= findViewById(R.id.editNumero)

        val bundle=intent.extras
        var contName : String? = null
        var contNumber : String? = null
        var contId : Int? = null

        if(bundle!=null){
            contName=bundle.getString("nome").toString()
            contNumber=bundle.getString("numero").toString()
            contId=bundle.getInt("id")
            editContNome.setText(contName)
            editContNum.setText(contNumber)
            btnAddCont.text= "Atualizar"

        }

        btnAddCont.setOnClickListener {
            if(editContNum.text.toString().isNotEmpty() && editContNome.text.toString().isNotEmpty()){
                val contInputNome =editContNome.text.toString()
                val contInputNum = editContNum.text.toString()
                if(contId!=null){
                    editCont(contId)
                }
                else{
                    saveCont(contInputNome, contInputNum)
                }
            }
            else{
                Toast.makeText(this, "Há um campo vazio", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener{
            finish()
        }
    }
}