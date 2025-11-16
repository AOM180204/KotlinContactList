package com.example.listadecontatos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.recyclerview.widget.RecyclerView
import com.example.listadecontatos.model.Contato
import android.widget.TextView
import com.example.listadecontatos.R

class ContatoAdapter : RecyclerView.Adapter<ContatoAdapter.ContViewHolder>() {

    private var contList : List<Contato> = emptyList()

    private var onDeleteClick : ((Contato)->Unit)? = null

    private var onUpdateClick : ((Contato)->Unit)? = null

    fun setOnDeleteClick(listener: (Contato)->Unit){
        onDeleteClick=listener
    }

    fun setOnUpdateClick(listener: (Contato)->Unit){
        onUpdateClick=listener
    }

    fun SetContList(contList: List<Contato>){
        this.contList=contList
        notifyDataSetChanged()
    }
    inner class ContViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val name = itemView.findViewById<TextView>(R.id.nomeCont)
        val num = itemView.findViewById<TextView>(R.id.numCont)
        val edit = itemView.findViewById<ImageButton>(R.id.editButton)
        val delete = itemView.findViewById<ImageButton>(R.id.deleteButton)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContViewHolder {
        val layoutInflater= LayoutInflater.from(parent.context)
        val itemView = layoutInflater.inflate(R.layout.item_list, parent, false)
        return ContViewHolder(itemView)
    }

    override fun onBindViewHolder(
        holder: ContViewHolder,
        position: Int
    ) {
        val cont=contList[position]
        val name= cont.Nome
        val num= cont.Num
        holder.itemView.findViewById<TextView>(R.id.nomeCont).text=name
        holder.itemView.findViewById<TextView>(R.id.numCont).text=num

        holder.delete.setOnClickListener {
            onDeleteClick?.invoke(cont)
        }

        holder.edit.setOnClickListener {
            onUpdateClick?.invoke(cont)
        }

    }

    override fun getItemCount(): Int {
        return contList.size
    }



}