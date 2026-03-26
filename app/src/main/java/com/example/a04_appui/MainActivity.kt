package com.example.a04_appui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.*
import com.example.a04_appui.adapter.ProdutoAdapter
import com.example.a04_appui.model.Produto
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ProdutoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerProdutos)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        adapter = ProdutoAdapter(listaEletronicos())

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_eletronicos -> adapter.atualizarLista(listaEletronicos())
                R.id.nav_roupas -> adapter.atualizarLista(listaRoupas())
                R.id.nav_livros -> adapter.atualizarLista(listaLivros())
            }
            true
        }
    }

    private fun listaEletronicos() = listOf(
        Produto("Smartphone", 1999.99, R.drawable.ic_launcher_foreground),
        Produto("Notebook", 3500.0, R.drawable.ic_launcher_foreground)
    )

    private fun listaRoupas() = listOf(
        Produto("Camiseta", 59.90, R.drawable.ic_launcher_foreground),
        Produto("Jaqueta", 199.90, R.drawable.ic_launcher_foreground)
    )

    private fun listaLivros() = listOf(
        Produto("Kotlin para Android", 89.90, R.drawable.ic_launcher_foreground),
        Produto("Arquitetura de Software", 120.0, R.drawable.ic_launcher_foreground)
    )
}