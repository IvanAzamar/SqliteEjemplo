package com.example.sqliteejemplo

import android.content.ContentValues
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity() {
    val baseDatosAlumno = BaseDatosAlumnos(
        this, BaseDatosAlumnos.DATABASE_NAME, null,
        BaseDatosAlumnos.DATABASE_VERSION
    )
    lateinit var nombre: EditText
    lateinit var edad: EditText
    lateinit var aprobado: Switch


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nombre = findViewById(R.id.etNombre)
        edad = findViewById(R.id.etEdad)
        aprobado = findViewById(R.id.swAprobado)

        findViewById<Button>(R.id.btnEnviar).setOnClickListener {
            val db = baseDatosAlumno.writableDatabase //abrir la base de datos en modo escritura
            val Contenedorvalores = ContentValues().apply {
                put(BaseDatosAlumnos.COLUMN_NOMBRE, nombre.text.toString())
                put(BaseDatosAlumnos.COLUMN_EDAD, edad.text.toString().toInt())
                put(BaseDatosAlumnos.COLUMN_APROBADO, aprobado.isChecked)
            }
            val res = db.insert(BaseDatosAlumnos.TABLE_ALUMNOS, null, Contenedorvalores)
            if (res.toInt() == -1) {
                Toast.makeText(this, "Error al insertar", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Alumno insertado", Toast.LENGTH_SHORT).show()

            }
            nombre.setText("")
            edad.setText("")
            aprobado.isChecked = false
            db.close()
        }

        findViewById<Button>(R.id.Eliminar).setOnClickListener {
            val db = baseDatosAlumno.writableDatabase
            val res = db.delete(
                BaseDatosAlumnos.TABLE_ALUMNOS,
                "${BaseDatosAlumnos.COLUMN_NOMBRE}=?",
                arrayOf(nombre.toString())
            )
            if (res.toInt() == -1) {
                Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Alumno eliminado", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnConsultar).setOnClickListener {
            val db = baseDatosAlumno.readableDatabase
            val cursor = db.query(BaseDatosAlumnos.TABLE_ALUMNOS, null, "${BaseDatosAlumnos.COLUMN_NOMBRE}=?", arrayOf(nombre.text.toString()), null, null, null)
            if(cursor.moveToFirst()){
                val indiceNombre = cursor.getColumnIndex(BaseDatosAlumnos.COLUMN_NOMBRE)
                val indiceEdad = cursor.getColumnIndex(BaseDatosAlumnos.COLUMN_EDAD)
                val indiceAprobado = cursor.getColumnIndex(BaseDatosAlumnos.COLUMN_APROBADO)
                nombre.setText(cursor.getString(indiceNombre))
                edad.setText(cursor.getInt(indiceEdad).toString())
                aprobado.isChecked = cursor.getInt(indiceAprobado) == 1
            }else{
                Toast.makeText(this, "No existe el alumno", Toast.LENGTH_SHORT).show()
            }
            db.close()
        }
    }
}