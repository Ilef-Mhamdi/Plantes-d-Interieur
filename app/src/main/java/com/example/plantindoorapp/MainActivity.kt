package com.example.plantindoorapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: PlantListAdapter
    private lateinit var etSearch: EditText
    private lateinit var lvPlants: ListView
    private lateinit var tvCount: TextView

    // petits conseils qui s’affichent en bas
    private val tips = listOf(
        "Astuce : commence par les plantes “Facile” près d’une fenêtre.",
        "Astuce : les plantes “Moyen” aiment la lumière douce, pas le soleil direct.",
        "Astuce : pour les “Difficile”, surveille bien l’arrosage et l’humidité.",
        "Astuce : regroupe plusieurs plantes pour créer un coin jungle.",
        "Astuce : ne laisse jamais d’eau stagnante dans les soucoupes."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etSearch = findViewById(R.id.etSearch)
        lvPlants = findViewById(R.id.lvPlants)
        tvCount = findViewById(R.id.tvCount)
        val btnFavorites = findViewById<Button>(R.id.btnFavorites)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        val btnNavHome = findViewById<LinearLayout>(R.id.btnNavHome)
        val btnNavTips = findViewById<LinearLayout>(R.id.btnNavTips)
        val btnNavProfile = findViewById<LinearLayout>(R.id.btnNavProfile)

        btnNavHome.setOnClickListener {
            // rien de spécial, tu es déjà sur l’écran principal
            lvPlants.smoothScrollToPosition(0)
        }

        btnNavTips.setOnClickListener {
            startActivity(Intent(this, TipsActivity::class.java))
        }

        btnNavProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }


        adapter = PlantListAdapter(emptyList()) { plantId ->
            val intent = Intent(this, PlantDetailActivity::class.java)
            intent.putExtra("PLANT_ID", plantId)
            startActivity(intent)
        }
        lvPlants.adapter = adapter

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateList(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnFavorites.setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }
        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddPlantActivity::class.java))
        }

        updateList()
    }

    private fun updateList(query: String = "") {
        val plants = PlantRepository.getAllPlants().filter {
            it.name.lowercase().contains(query.lowercase()) ||
                    it.maintenanceLevel.lowercase().contains(query.lowercase())
        }
        adapter.updatePlants(plants)

        // compteur
        tvCount.text = "${plants.size} plantes affichées"


    }

    override fun onResume() {
        super.onResume()
        updateList(etSearch.text.toString())
    }

    // Adapter custom pour la liste
    inner class PlantListAdapter(
        private var plants: List<Plant>,
        private val onPlantClick: (Int) -> Unit
    ) : BaseAdapter() {

        fun updatePlants(newPlants: List<Plant>) {
            plants = newPlants
            notifyDataSetChanged()
        }

        override fun getCount() = plants.size
        override fun getItem(position: Int) = plants[position]
        override fun getItemId(position: Int) = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val view = convertView ?: LayoutInflater.from(parent.context)
                .inflate(R.layout.plant_list_item, parent, false)

            val plant = plants[position]
            val ivPhoto = view.findViewById<ImageView>(R.id.ivPlantPhoto)
            val tvName = view.findViewById<TextView>(R.id.tvPlantName)
            val tvLevel = view.findViewById<TextView>(R.id.tvPlantLevel)
            val ivFavorite = view.findViewById<ImageView>(R.id.ivFavorite)

            ivPhoto.setImageResource(plant.imageResId)
            tvName.text = plant.name
            tvLevel.text = plant.maintenanceLevel

            // Couleur différente selon le niveau
            when (plant.maintenanceLevel.lowercase()) {
                "facile" -> tvLevel.setBackgroundColor(0xFF81C784.toInt())   // vert clair
                "moyen" -> tvLevel.setBackgroundColor(0xFF4CAF50.toInt())    // vert moyen
                "difficile" -> tvLevel.setBackgroundColor(0xFF2E7D32.toInt())// vert foncé
                else -> tvLevel.setBackgroundColor(0xFF4CAF50.toInt())
            }

            ivFavorite.setImageResource(
                if (plant.isFavorite) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )

            view.setOnClickListener { onPlantClick(plant.id) }
            return view
        }
    }
}
