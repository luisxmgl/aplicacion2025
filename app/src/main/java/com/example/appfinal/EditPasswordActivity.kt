package com.example.appfinal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditPasswordActivity : AppCompatActivity() {

    private lateinit var db: DBHelper
    private lateinit var editNewPass: EditText
    private lateinit var btnConfirmar: Button
    private var usuario: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_password)

        // Inicializar base de datos
        db = DBHelper(this)

        // Recibir el usuario actual desde MainActivity
        usuario = intent.getStringExtra("usuario") ?: ""

        // Referencias a los elementos del layout
        editNewPass = findViewById(R.id.editNewPass)
        btnConfirmar = findViewById(R.id.btnConfirmar)

        // Acción del botón
        btnConfirmar.setOnClickListener {
            val nuevaPass = editNewPass.text.toString()
            if (nuevaPass.isNotEmpty()) {
                if (db.editarPassword(usuario, nuevaPass)) {
                    Toast.makeText(this, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                    finish() // volver a MainActivity
                } else {
                    Toast.makeText(this, "Error al actualizar contraseña", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Ingresa una nueva contraseña", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
