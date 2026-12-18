package ec.edu.istg.dispositivos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class LibroAdapter(
    private val context: Context,
    private val datos: List<Libro>
) : BaseAdapter() {

    private class ViewHolder(v: View) {
        val ivPortada: ImageView = v.findViewById(R.id.ivPortada)
        val tvTitulo: TextView = v.findViewById(R.id.tvTitulo)
        val tvAutor: TextView = v.findViewById(R.id.tvAutor)
    }

    override fun getCount() = datos.size
    override fun getItem(position: Int) = datos[position]
    override fun getItemId(position: Int) = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val fila: View
        val holder: ViewHolder
        if (convertView == null) {
            fila = LayoutInflater.from(context).inflate(R.layout.item_libro, parent, false)
            holder = ViewHolder(fila)
            fila.tag = holder
        } else {
            fila = convertView
            holder = convertView.tag as ViewHolder
        }
        val libro = datos[position]
        holder.ivPortada.setImageResource(libro.portada)
        holder.tvTitulo.text = libro.titulo
        holder.tvAutor.text = libro.autor
        return fila
    }
}