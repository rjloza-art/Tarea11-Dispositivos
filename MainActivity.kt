package ec.edu.istg.dispositivos

import android.widget.ListView
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val lvDispositivos = findViewById<ListView>(R.id.lvDispositivos)
            val adapter = DispositivoAdapter(this, Catalogo.dispositivos)
            lvDispositivos.adapter = adapter
            lvDispositivos.setOnItemClickListener { _, _, position, _ ->
                val dispositivo = Catalogo.dispositivos[position]
                val intent = android.content.Intent(this, DetalleDispositivoActivity::class.java).apply {
                    putExtra("NOMBRE", dispositivo.nombre)
                    putExtra("DESCRIPCION", dispositivo.descripcion)
                    putExtra("ICONO", dispositivo.icono)
                }
                startActivity(intent)
            }
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}