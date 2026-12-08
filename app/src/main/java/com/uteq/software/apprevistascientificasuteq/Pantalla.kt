package com.uteq.software.apprevistascientificasuteq

import android.graphics.Color
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isInvisible
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

fun AppCompatActivity.configurarLista(
    titulo: String, adaptador: RecyclerView.Adapter<*>,
    subtitulo: String = "", conAtras: Boolean = false, recargar: () -> Unit
) {
    activarBordes()
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo
    findViewById<TextView>(R.id.subtitulo).mostrar(subtitulo)
    findViewById<ImageButton>(R.id.atras).apply {
        isVisible = conAtras
        setOnClickListener { finish() }
    }
    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    val lista = findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    ajustarBarras(lista)
}

/** Iconos claros arriba (sobre el verde) y oscuros abajo. */
fun AppCompatActivity.activarBordes() = enableEdgeToEdge(
    statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
    navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
)

/** La cabecera verde llega hasta la barra de estado; el contenido respeta la inferior. */
fun AppCompatActivity.ajustarBarras(contenido: View) {
    val cabecera = findViewById<View>(R.id.cabecera)
    val arriba = cabecera.paddingTop
    val abajo = contenido.paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        )
        v.updatePadding(left = i.left, right = i.right)
        cabecera.updatePadding(top = arriba + i.top)
        contenido.updatePadding(bottom = abajo + i.bottom)
        w
    }
}

fun AppCompatActivity.mostrarEstado(texto: String, cargando: Boolean = false) {
    findViewById<TextView>(R.id.estado).text = texto
    findViewById<View>(R.id.progreso).isInvisible = !cargando
}
