package com.example.myreciclerview.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.Jojo
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.ItemJojoBinding


class JojoViewHolder(view: View) :RecyclerView.ViewHolder(view){

    val binding = ItemJojoBinding.bind(view)

    //Aquesta funció pot tenir qualsevol nom i es cridarà per cada item de la llista automaticament
    fun render(JojoModel:Jojo, onClickListener:(Jojo)->Unit)
    {
        //binding.tvJojoName.text = JojoModel.jojo
        //binding.tvRealName.text = JojoModel.realName
        //binding.tvRealPublisher.text = JojoModel.publisher

        //Fem servir la llibreria Glide per importar fotos a partir d'una URL
        Glide.with(binding.ivJojo).load(JojoModel.photo).into(binding.ivJojo)
        //itemView fa referènia a tota la superficie de l'item
        itemView.setOnClickListener{onClickListener(JojoModel)}
    }
}