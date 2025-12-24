package com.example.plantindoorapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class FavoritesActivity : AppCompatActivity() {

    private lateinit var lvFavorites: ListView
    private lateinit var tvEmpty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        lvFavorites = findViewById(R.id.lvFavorites)
        tvEmpty = findViewById(R.id.tvEmpty)
    }

    override fun onResume() {
        super.onResume()
        val favorites = PlantRepository.getFavoritePlants()
        if (favorites.isEmpty()) {
            lvFavorites.visibility = android.view.View.GONE
            tvEmpty.visibility = android.view.View.VISIBLE
        } else {
            lvFavorites.visibility = android.view.View.VISIBLE
            tvEmpty.visibility = android.view.View.GONE
            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                favorites.map { "⭐ ${it.name} • ${it.maintenanceLevel}" }
            )
            lvFavorites.adapter = adapter
        }
    }
}

