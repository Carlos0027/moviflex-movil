package com.example.moviflexs

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GanaciaeHistorial : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ganaciae_historial)

    }

    fun irPerfilConducto(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, PerfilConductor::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
}