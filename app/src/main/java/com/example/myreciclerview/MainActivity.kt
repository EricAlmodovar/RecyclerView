package com.example.myreciclerview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myreciclerview.adapter.JojoAdapter
import com.example.myreciclerview.databinding.ActivityMainBinding
import com.example.myreciclerview.databinding.ActivityResultBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initRecyclerView()
    }
    //Mètode encaregat de inflar el recyclerview amb els elements de la llista i el layout de item específic
    fun initRecyclerView()
    {
        binding.recyclerJojo.layoutManager=LinearLayoutManager(this)
        binding.recyclerJojo.adapter=JojoAdapter(JojoProvider.jojoLists, { superHero -> onItemSelected(superHero)})

    }
    //Creem la funció lambda que ens servirà per assignar a cada item del recyclerView una funció específica.
    fun onItemSelected(jojo: Jojo) {
        // Es vital llamar a prefs antes de goToDetail
        CharacterInformation.prefs.saveName(jojo.jojo)
        CharacterInformation.prefs.saveLastname(jojo.realName)
        CharacterInformation.prefs.saveFormal(jojo.publisher)

        goToDetail()
    }

    private fun goToDetail()
    {
        startActivity(Intent(this,ResultActivity::class.java))
    }
}