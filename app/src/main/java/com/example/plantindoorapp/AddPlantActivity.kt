package com.example.plantindoorapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddPlantActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_plant)

        val etName = findViewById<EditText>(R.id.etName)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val spLevel = findViewById<Spinner>(R.id.spLevel)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val levels = arrayOf("Facile", "Moyen", "Difficile")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, levels)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spLevel.adapter = adapter

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val desc = etDescription.text.toString().trim()
            val level = spLevel.selectedItem.toString()

            if (name.isNotEmpty() && desc.isNotEmpty()) {
                val newPlant = Plant(
                    id = 0,
                    name = name,
                    description = desc,
                    maintenanceLevel = level,
                    imageResId = R.drawable.placeholder_plant
                )
                PlantRepository.addPlant(newPlant)
                Toast.makeText(this, "✅ Plante ajoutée à votre collection", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "❌ Remplissez tous les champs", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
