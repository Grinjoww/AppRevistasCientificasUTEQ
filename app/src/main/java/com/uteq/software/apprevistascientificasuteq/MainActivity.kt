package com.uteq.software.apprevistascientificasuteq

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.uteq.software.apprevistascientificasuteq.adapters.RevistaAdapter
import com.uteq.software.apprevistascientificasuteq.api.Api
import com.uteq.software.apprevistascientificasuteq.models.Revista

class MainActivity : AppCompatActivity() {
    private val datos = mutableListOf<Revista>()
    private val adaptador = RevistaAdapter(datos)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        configurarLista(
            "Revistas científicas", adaptador,
            subtitulo = "Universidad Técnica Estatal de Quevedo"
        ) { cargar() }
        cargar()
    }

    private fun cargar() {
        mostrarEstado("Cargando revistas…", cargando = true)
        Api.cancelar(this, this)
        Api.get(this, this, "journals.php", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Revista.desde(it)) }
            adaptador.notifyDataSetChanged()
            findViewById<RecyclerView>(R.id.lista).scheduleLayoutAnimation()
            mostrarEstado(
                if (datos.isEmpty()) "Sin revistas · Tocar para actualizar"
                else "${datos.size} revistas · Tocar para actualizar"
            )
        }, { mostrarEstado("$it · Tocar para reintentar") })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
