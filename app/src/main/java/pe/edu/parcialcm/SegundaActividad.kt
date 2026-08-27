package pe.edu.parcialcm

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundaActividad : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda_actividad)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val tvNombre = findViewById<TextView>(R.id.tv_nombre)
        val tvApellido = findViewById<TextView>(R.id.tv_apellido)

        val nombre = intent.getStringExtra(NombreTrabajador)
        val apellido = intent.getStringExtra(ApellidoTrabajador)

        tvNombre.text = "Bien hecho $nombre $apellido"


    }
}