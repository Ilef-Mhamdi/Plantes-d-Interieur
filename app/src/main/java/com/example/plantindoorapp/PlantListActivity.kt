package com.example.plantindoorapp

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class PlantListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_plant_list)

        val listView = findViewById<ListView>(R.id.lvPlants)

        val plants = PlantRepository.getAllPlants()
        val names = plants.map { "${it.name} (${it.maintenanceLevel})" }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, names)
        listView.adapter = adapter

        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val plant = plants[position]
            val intent = Intent(this, PlantDetailActivity::class.java)
            intent.putExtra("PLANT_ID", plant.id)
            startActivity(intent)
        }
    }
}
