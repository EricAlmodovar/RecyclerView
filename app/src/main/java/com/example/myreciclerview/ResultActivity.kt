package com.example.myreciclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myreciclerview.CharacterInformation.Companion.prefs
import com.example.myreciclerview.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        initUI()
    }

    fun initUI() {
        binding.btnBack.setOnClickListener {
            CharacterInformation.prefs.wipe()
            finish()
        }

        // Cargamos los datos guardados en Prefs en sus respectivos TextViews
        binding.tvName.text = "Personatge: ${CharacterInformation.prefs.getName()}"
        binding.tvRealName.text = "Nom Real: ${CharacterInformation.prefs.getLastname()}"
        binding.tvRealPublisher.text = "Publicat per: ${CharacterInformation.prefs.getFormal()}"
    }
}