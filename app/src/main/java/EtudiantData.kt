package com.example.gestionu

data class Etudiant(
    val matricule: String,
    val nom: String,
    val prenom: String,
    val filiere: String,
    val niveau: String,
    val email: String
)

object EtudiantData {
    val listeEtudiants = mutableListOf(
        Etudiant("ETU-001", "Traoré", "Amadou", "Génie Logiciel", "Licence 3", "amadou.traore@gestionu.ml"),
        Etudiant("ETU-002", "Coulibaly", "Fatoumata", "Réseaux & Télécoms", "Licence 2", "f.coulibaly@gestionu.ml"),
        Etudiant("ETU-003", "Diallo", "Oumar", "Informatique de Gestion", "Licence 3", "oumar.diallo@gestionu.ml")
    )
}