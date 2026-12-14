package com.example.gestionu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConnexionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_connexion)

        val etEmail = findViewById<EditText>(R.id.etEmailConnexion)
        val etPassword = findViewById<EditText>(R.id.etPasswordConnexion)
        val btnValider = findViewById<Button>(R.id.btnValiderConnexion)
        val btnRetour = findViewById<Button>(R.id.btnRetourAccueil1)

        btnValider.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Connexion réussie !", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, DetailsActivity::class.java))
                finish()
            }
        }

        btnRetour.setOnClickListener {
            finish()
        }
    }
}