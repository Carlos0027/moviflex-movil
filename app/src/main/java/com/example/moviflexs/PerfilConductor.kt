package com.example.moviflexs

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PerfilConductor : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil_conductor)

    }

    fun irMainActivityy(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, MainActivity::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
    fun irInformacionDelVehiculo(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, InformacionVehiculo::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
    fun irGanancia(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, GanaciaeHistorial::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
}