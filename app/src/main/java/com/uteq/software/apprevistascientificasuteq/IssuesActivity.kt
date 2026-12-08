package com.uteq.software.apprevistascientificasuteq

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.uteq.software.apprevistascientificasuteq.adapters.IssueAdapter
import com.uteq.software.apprevistascientificasuteq.api.Api
import com.uteq.software.apprevistascientificasuteq.models.Issue

class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private val adaptador = IssueAdapter(datos)
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("journal_id").orEmpty()
        if (id.isBlank()) { finish(); return }
        configurarLista(
            "Ediciones", adaptador,
            subtitulo = intent.getStringExtra("titulo").orEmpty(), conAtras = true
        ) { cargar() }
        cargar()
    }

    private fun cargar() {
        mostrarEstado("Cargando ediciones…", cargando = true)
        Api.cancelar(this, this)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
            adaptador.notifyDataSetChanged()
            findViewById<RecyclerView>(R.id.lista).scheduleLayoutAnimation()
            mostrarEstado(
                if (datos.isEmpty()) "Sin ediciones · Tocar para actualizar"
                else "${datos.size} ediciones · Tocar para actualizar"
            )
        }, { mostrarEstado("$it · Tocar para reintentar") })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
