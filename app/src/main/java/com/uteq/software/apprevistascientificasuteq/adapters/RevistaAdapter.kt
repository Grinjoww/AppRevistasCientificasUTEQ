package com.uteq.software.apprevistascientificasuteq.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.uteq.software.apprevistascientificasuteq.IssuesActivity
import com.uteq.software.apprevistascientificasuteq.R
import com.uteq.software.apprevistascientificasuteq.limpio
import com.uteq.software.apprevistascientificasuteq.models.Revista
import com.uteq.software.apprevistascientificasuteq.mostrar

class RevistaAdapter(private val datos: List<Revista>) :
    RecyclerView.Adapter<RevistaAdapter.Holder>() {
    class Holder(p: android.view.View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val sigla: TextView = p.findViewById(R.id.sigla)
        val descripcion: TextView = p.findViewById(R.id.descripcion)
        val portada: ImageView = p.findViewById(R.id.portada)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int): Holder = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_revista, p, false)
    )
    override fun getItemCount() = datos.size
    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = x.nombre
        h.sigla.mostrar(x.sigla.limpio().uppercase())
        h.descripcion.mostrar(
            HtmlCompat.fromHtml(x.descripcion.limpio(), HtmlCompat.FROM_HTML_MODE_LEGACY)
                .toString().replace(Regex("\\s+"), " ").trim()
        )
        Glide.with(h.portada).load(x.portada)
            .placeholder(R.drawable.ic_portada)
            .error(R.drawable.ic_portada).into(h.portada)
        h.itemView.setOnClickListener {
            val i = Intent(it.context, IssuesActivity::class.java)
            i.putExtra("journal_id", x.id)
            i.putExtra("titulo", x.nombre)
            it.context.startActivity(i)
        }
    }
}
