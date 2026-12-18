package ec.edu.istg.dispositivos

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleDispositivoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_dispositivo)

        val nombre = intent.getStringExtra("NOMBRE")
        val descripcion = intent.getStringExtra("DESCRIPCION")
        val icono = intent.getIntExtra("ICONO", R.drawable.ic_telefono)

        findViewById<TextView>(R.id.tvDetalleNombre).text = nombre
        findViewById<TextView>(R.id.tvDetalleDescripcion).text = descripcion
        findViewById<ImageView>(R.id.ivDetalleIcono).setImageResource(icono)
    }
}