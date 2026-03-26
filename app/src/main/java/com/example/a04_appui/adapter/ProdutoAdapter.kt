package com.example.a04_appui.adapter

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.a04_appui.R
import com.example.a04_appui.model.Produto
import java.text.NumberFormat
import java.util.*

class ProdutoAdapter(private var lista: List<Produto>) :
    RecyclerView.Adapter<ProdutoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nome: TextView = view.findViewById(R.id.tvNome)
        val preco: TextView = view.findViewById(R.id.tvPreco)
        val imagem: ImageView = view.findViewById(R.id.imgProduto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produto = lista[position]

        holder.nome.text = produto.nome

        val formato = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        holder.preco.text = formato.format(produto.preco)

        holder.imagem.setImageResource(produto.imagem)
    }

    override fun getItemCount() = lista.size

    fun atualizarLista(novaLista: List<Produto>) {
        lista = novaLista
        notifyDataSetChanged()
    }
}