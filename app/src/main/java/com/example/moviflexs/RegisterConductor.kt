package com.example.moviflexs

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterConductor : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register_conductor)

    }
    fun irLoginConductor(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, LoginConductor::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
    fun irLoginConductor01(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, LoginConductor::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
}