package com.exemplo.meuprimeiroapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SegundaActivity : AppCompatActivity() {

    private lateinit var listaNomes: MutableList<String>
    private lateinit var prefs: android.content.SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        prefs = getSharedPreferences("meu_app", android.content.Context.MODE_PRIVATE)
        listaNomes = carregarLista()

        val recycler = findViewById<RecyclerView>(R.id.recyclerNomes)
        val btnLimpar = findViewById<Button>(R.id.btnLimpar)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Se a tela recebeu dados via Intent, usa esses dados
        val listaRecebida = intent.getStringArrayExtra("LISTA_NOMES")
        if (listaRecebida != null && listaRecebida.isNotEmpty()) {
            listaNomes.clear()
            listaNomes.addAll(listaRecebida.toList())
            salvarLista()
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = NomesAdapter(listaNomes)

        btnLimpar.setOnClickListener {
            listaNomes.clear()
            salvarLista()
            recycler.adapter = NomesAdapter(listaNomes)
            Toast.makeText(this, "Lista limpa!", Toast.LENGTH_SHORT).show()
        }

        btnVoltar.setOnClickListener {
            finish()
        }
    }

    private fun salvarLista() {
        val editor = prefs.edit()
        val json = com.google.gson.Gson().toJson(listaNomes)
        editor.putString("CHAVE_LISTA", json)
        editor.apply()
    }

    private fun carregarLista(): MutableList<String> {
        val json = prefs.getString("CHAVE_LISTA", null)
        return if (json != null) {
            com.google.gson.Gson().fromJson(
                json,
                object : com.google.gson.reflect.TypeToken<List<String>>() {}.type
            ).toMutableList()
        } else {
            mutableListOf()
        }
    }

    inner class NomesAdapter(private val lista: List<String>) :
        androidx.recyclerview.widget.RecyclerView.Adapter<NomesAdapter.ViewHolder>() {

        class ViewHolder(itemView: android.view.View) :
            androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
            val txt: android.widget.TextView =
                itemView.findViewById(R.id.txtItem)
        }

        override fun onCreateViewHolder(
            parent: android.view.ViewGroup, viewType: Int
        ): ViewHolder {
            val view = android.view.LayoutInflater.from(parent.context)
                .inflate(R.layout.item_nome, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.txt.text = lista[position]
        }

        override fun getItemCount(): Int = lista.size
    }
}
