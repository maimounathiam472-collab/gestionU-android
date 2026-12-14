package com.example.gestionu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class InscriptionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inscription)

        val etMatricule = findViewById<EditText>(R.id.etMatricule)
        val etNom = findViewById<EditText>(R.id.etNom)
        val etPrenom = findViewById<EditText>(R.id.etPrenom)
        val etFiliere = findViewById<EditText>(R.id.etFiliere)
        val etNiveau = findViewById<EditText>(R.id.etNiveau)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnEnregistrer = findViewById<Button>(R.id.btnEnregistrer)

        btnEnregistrer.setOnClickListener {
            val matricule = etMatricule.text.toString().trim()
            val nom = etNom.text.toString().trim()
            val prenom = etPrenom.text.toString().trim()
            val filiere = etFiliere.text.toString().trim()
            val niveau = etNiveau.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (matricule.isEmpty() || nom.isEmpty() || prenom.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs obligatoires", Toast.LENGTH_SHORT).show()
            } else {
                val nouvelEtudiant = Etudiant(matricule, nom, prenom, filiere, niveau, email)
                EtudiantData.listeEtudiants.add(nouvelEtudiant)
                Toast.makeText(this, "Étudiant enregistré avec succès !", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}