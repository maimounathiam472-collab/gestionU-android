package com.example.gestionu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RechercheActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recherche)

        val etRecherche = findViewById<EditText>(R.id.etRecherche)
        val btnRechercher = findViewById<Button>(R.id.btnRechercher)
        val tvResultat = findViewById<TextView>(R.id.tvResultat)

        btnRechercher.setOnClickListener {
            val requete = etRecherche.text.toString().trim().lowercase()
            if (requete.isEmpty()) {
                tvResultat.text = "Veuillez entrer un matricule ou un nom."
                return@setOnClickListener
            }

            val resultats = EtudiantData.listeEtudiants.filter {
                it.matricule.lowercase().contains(requete) ||
                        it.nom.lowercase().contains(requete) ||
                        it.prenom.lowercase().contains(requete)
            }

            if (resultats.isEmpty()) {
                tvResultat.text = "Aucun étudiant trouvé pour \"$requete\"."
            } else {
                tvResultat.text = resultats.joinToString("\n\n") {
                    "Matricule : ${it.matricule}\nNom : ${it.nom} ${it.prenom}\nFilière : ${it.filiere} (${it.niveau})\nEmail : ${it.email}"
                }
            }
        }
    }
}