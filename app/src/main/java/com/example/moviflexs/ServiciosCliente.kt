package com.example.moviflexs

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ServiciosCliente : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_servicios_cliente)

    }
    fun irPerfilClientee(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, PerfilCliente::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
    fun irInformacionDelServicioC(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, InformacionDelServicioC::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
}