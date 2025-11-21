package com.example.moviflexs

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ElegirRol : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_elegir_rol)


        val btnRegisterClient: Button = findViewById(R.id.registerAsClientButton)
        val btnRegisterDriver: Button = findViewById(R.id.registerAsDriverButton)

        btnRegisterClient.setOnClickListener {
            val intent = Intent(this, RegisterCliente::class.java)
            intent.putExtra("USER_ROLE", "CLIENT")
            startActivity(intent)
        }

        btnRegisterDriver.setOnClickListener {
            val intent = Intent(this, RegisterConductor::class.java)
            intent.putExtra("USER_ROLE", "DRIVER")
            startActivity(intent)
        }
    }


    fun irRegisterCliente(view: View) {
        val intent = Intent(this, RegisterCliente::class.java)
        intent.putExtra("USER_ROLE", "CLIENT") // Se dirige a RegisterActivity
        startActivity(intent)
    }

    fun irRegisterConductor(view: View) {
        val intent = Intent(this, RegisterConductor::class.java)
        intent.putExtra("USER_ROLE", "DRIVER") // Se dirige a RegisterActivity
        startActivity(intent)
    }

    fun irALogin(view: View) {
        val intent = Intent(this, LoginCliente::class.java)
        startActivity(intent)
    }
}
