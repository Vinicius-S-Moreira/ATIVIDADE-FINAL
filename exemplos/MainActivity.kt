package com.exemplo.meuprimeiroapp

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    private lateinit var listaNomes: MutableList<String>
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("meu_app", Context.MODE_PRIVATE)
        listaNomes = carregarLista()

        val edtNovoNome = findViewById<EditText>(R.id.edtNovoNome)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val btnVerLista = findViewById<Button>(R.id.btnVerLista)

        // Botão: adicionar nome digitado à lista e salvar
        btnAdicionar.setOnClickListener {
            val novoNome = edtNovoNome.text.toString().trim()
            if (novoNome.isNotBlank()) {
                listaNomes.add(novoNome)
                salvarLista()
                edtNovoNome.text.clear()
                Toast.makeText(this, "Nome adicionado: $novoNome", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Digite um nome válido", Toast.LENGTH_SHORT).show()
            }
        }

        // Botão: abrir a segunda tela e enviar a lista
        btnVerLista.setOnClickListener {
            val intent = Intent(this, SegundaActivity::class.java)
            intent.putExtra("LISTA_NOMES", listaNomes.toTypedArray())
            startActivity(intent)
        }
    }

    private fun salvarLista() {
        val editor = prefs.edit()
        val json = Gson().toJson(listaNomes)
        editor.putString("CHAVE_LISTA", json)
        editor.apply()
    }

    private fun carregarLista(): MutableList<String> {
        val json = prefs.getString("CHAVE_LISTA", null)
        return if (json != null) {
            Gson().fromJson(json, object : TypeToken<List<String>>() {}.type)
                .toMutableList()
        } else {
            mutableListOf("Ana", "Bruno") // lista inicial padrão
        }
    }
}
