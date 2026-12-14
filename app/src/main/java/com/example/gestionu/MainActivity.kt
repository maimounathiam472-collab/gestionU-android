package com.example.gestionu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnNavConnexion).setOnClickListener {
            startActivity(Intent(this, ConnexionActivity::class.java))
        }

        findViewById<Button>(R.id.btnNavInscription).setOnClickListener {
            startActivity(Intent(this, InscriptionActivity::class.java))
        }

        findViewById<Button>(R.id.btnNavRecherche).setOnClickListener {
            startActivity(Intent(this, RechercheActivity::class.java))
        }

        findViewById<Button>(R.id.btnNavDetails).setOnClickListener {
            startActivity(Intent(this, DetailsActivity::class.java))
        }
    }
}