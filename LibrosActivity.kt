package ec.edu.istg.dispositivos

import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity

class LibrosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_libros)

        val gvLibros = findViewById<GridView>(R.id.gvLibros)
        gvLibros.adapter = LibroAdapter(this, CatalogoLibros.libros)
    }
}