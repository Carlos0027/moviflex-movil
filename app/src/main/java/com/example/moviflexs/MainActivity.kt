package com.example.moviflexs

import android.content.Intent
import android.os.Bundle
import android.view.View // Importa la clase View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }

    /**
     * Esta función es llamada cuando se hace clic en el botón "Seguir".
     * El atributo android:onClick="goToLogin" en el XML del botón
     * hace que se ejecute este método.
     * @param view El botón que fue presionado.
     */
    fun irElegirRol(view: View) {
        // Crea un Intent para abrir LoginActivity
        val intent = Intent(this, ElegirRol::class.java)
        // Inicia la nueva actividad
        startActivity(intent)
    }
}
