package com.example.movilesviewholder

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.movilesviewholder.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.rvwNews.layoutManager =
            LinearLayoutManager(this)
        binding.rvwNews.adapter =
            NoticiaAdapter(getNews())
    }
    fun getNews(): List<Noticia> {
        val noticias = listOf(Noticia("Titulo1","nose"),
            Noticia("Titulo2","nose"),
            Noticia("Titulo3","nose"),
            Noticia("Titulo4","nose"),
            Noticia("Titulo5","nose")
        )
        return noticias
    }
}