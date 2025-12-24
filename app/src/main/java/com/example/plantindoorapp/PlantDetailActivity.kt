package com.example.plantindoorapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PlantDetailActivity : AppCompatActivity() {

    private var plantId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_plant_detail)

        plantId = intent.getIntExtra("PLANT_ID", -1)

        val plant = PlantRepository.getAllPlants().find { it.id == plantId }

        if (plant == null) {
            Toast.makeText(this, "❌ Erreur: plante introuvable", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val tvLevel = findViewById<TextView>(R.id.tvLevel)
        val ivPlant = findViewById<ImageView>(R.id.ivPlant)
        val ivFavorite = findViewById<ImageView>(R.id.ivFavorite)

        tvName.text = plant.name
        tvDescription.text = plant.description
        tvLevel.text = "Niveau d'entretien : ${plant.maintenanceLevel}"

        ivPlant.setImageResource(plant.imageResId)

        fun refreshFavoriteIcon() {
            val current = PlantRepository.getAllPlants().find { it.id == plantId }?.isFavorite ?: false
            ivFavorite.setImageResource(
                if (current) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )
        }

        refreshFavoriteIcon()

        ivFavorite.setOnClickListener {
            val isNowFavorite = PlantRepository.toggleFavorite(plantId)
            refreshFavoriteIcon()
            Toast.makeText(
                this,
                if (isNowFavorite) "⭐ Ajoutée aux favoris" else "💔 Retirée des favoris",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
