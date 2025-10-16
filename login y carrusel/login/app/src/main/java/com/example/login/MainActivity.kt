package com.example.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    private val usuarioValido = "David"
    private val contrasenaValida = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsuario = findViewById<EditText>(R.id.etUsuario)
        val etContrasena = findViewById<EditText>(R.id.etContrasena)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val usuarioIngresado = etUsuario.text.toString()
            val contrasenaIngresada = etContrasena.text.toString()

            if (usuarioIngresado == usuarioValido && contrasenaIngresada == contrasenaValida) {
                Toast.makeText(this, "Login exitoso. Bienvenido $usuarioIngresado", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, GaleriaActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
            }
        }
    }
}
