package com.example.myreciclerview.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.Jojo
import  com.example.myreciclerview.R

//Adjuntem una lambda expressió per poder adjuntar la funció per cada item
class JojoAdapter(private val jojoList:List<Jojo>, private val onClickListener:(Jojo)->Unit):RecyclerView.Adapter<JojoViewHolder>() {
    //Retornarà un ViewHolder per cada item de la llista superHeroList
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JojoViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        //Li assignem el layout definit específicament per cada element
        return JojoViewHolder(layoutInflater.inflate(R.layout.item_jojo,parent,false))
    }

    //Per cada item el que farà és cridar el mètode render
    override fun onBindViewHolder(holder: JojoViewHolder, position: Int) {
        val item = jojoList[position]

        //Cridem el mètode definit al ViewHolder
        holder.render(item,onClickListener)
    }

    override fun getItemCount(): Int = jojoList.size

}