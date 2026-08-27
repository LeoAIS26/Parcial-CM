package pe.edu.parcialcm

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pe.edu.parcialcm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var nombre = ""

        var apellido = ""

        var area = ""

        var areas = listOf("---","Logistica", "Administracion", "Planta")

        val cargos = mapOf(
            "Logistica" to listOf(
                Pair("Jefe logistico",1),
                Pair("Trabajador logistico",2)
            ),
            "Administracion" to listOf(
                Pair("Administrador", 1),
                Pair("Contador", 2),
                Pair("Economista", 3),
            ),
            "Planta" to listOf(
                Pair("Ingeniero ambiental", 1),
                Pair("Ingeniero civil", 2),
                Pair("Contructor", 3)
            )
        )

        val etCodigoTrabajador = findViewById<EditText>(R.id.et_codigo_trabajador)
        val etNombreTrabajador = findViewById<EditText>(R.id.et_nombre_trabajador)
        val chkSegundoNombreTrabajador = findViewById<CheckBox>(R.id.chk_segundo_nombre)
        val etSegundoNombreTrabajador = findViewById<EditText>(R.id.et_segundo_nombre_trabajador)
        val etApellidoPaternoTrabajador = findViewById<EditText>(R.id.et_apellido_paterno_trabajador)
        val etApellidoMaternoTrabajador = findViewById<EditText>(R.id.et_apellido_materno_trabajador)
        val etEdadTrabajador = findViewById<EditText>(R.id.et_edad_trabajador)
        val spAreaTrabajador = findViewById<Spinner>(R.id.sp_area_trabajador)
        val tvCargotrabajador = findViewById<TextView>(R.id.tv_cargo_trabajador)
        val tbCargotrabajador = findViewById<TableRow>(R.id.tb_cargo_trabajador)
        val btnRegister = findViewById<Button>(R.id.btn_registrar)

        nombre = etNombreTrabajador.text.toString().trim()

        apellido = etApellidoPaternoTrabajador.text.toString().trim()


        val adaptarAreas = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, areas)
        spAreaTrabajador.adapter = adaptarAreas

        tvCargotrabajador.visibility = View.GONE
        tbCargotrabajador.visibility = View.GONE

        chkSegundoNombreTrabajador.setOnCheckedChangeListener { button, validar ->
            etSegundoNombreTrabajador.isEnabled = validar
            if (!validar) etSegundoNombreTrabajador.text.clear()
        }

        spAreaTrabajador.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, position: Int, p3: Long) {
                area = areas[position]
                while (tbCargotrabajador.childCount > 1) {
                    tbCargotrabajador.removeViewAt(1)
                }

                if(position == 0) {
                    tvCargotrabajador.visibility = View.GONE
                    tbCargotrabajador.visibility = View.GONE
                } else{
                    tvCargotrabajador.visibility = View.VISIBLE
                    tbCargotrabajador.visibility = View.VISIBLE

                    val areaSeleccionada = cargos[area] ?: emptyList()

                    for (course in areaSeleccionada) {
                        val row = TableRow(this@MainActivity)

                        val tvNombreArea = TextView(this@MainActivity)
                        val chkArea = CheckBox(this@MainActivity)

                        tvNombreArea.text = course.first

                        row.addView(tvNombreArea)
                        row.addView(chkArea)

                        tbCargotrabajador.addView(row)
                    }
                }

            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }

        btnRegister.setOnClickListener {
            val cambio = Intent(this, SegundaActividad::class.java).apply {
                putExtra(NombreTrabajador, nombre)
                putExtra(ApellidoTrabajador, ApellidoTrabajador)
            }
            startActivity(cambio)
            Toast.makeText(this, NombreTrabajador, Toast.LENGTH_LONG).show()
        }







    }

}