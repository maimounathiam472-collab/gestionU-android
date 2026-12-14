package com.example.gestionu

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val tvListeEtudiants = findViewById<TextView>(R.id.tvListeEtudiants)
        val btnRetour = findViewById<Button>(R.id.btnRetour)

        if (EtudiantData.listeEtudiants.isEmpty()) {
            tvListeEtudiants.text = "Aucun étudiant enregistré."
        } else {
            tvListeEtudiants.text = EtudiantData.listeEtudiants.joinToString("\n--------------------\n") {
                "Matricule : ${it.matricule}\nNom : ${it.nom} ${it.prenom}\nFilière : ${it.filiere} (${it.niveau})\nEmail : ${it.email}"
            }
        }

        btnRetour.setOnClickListener {
            finish()
        }
    }
}