package com.example.plantindoorapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val etSearch = findViewById<EditText>(R.id.etSearch)
        val lvResults = findViewById<ListView>(R.id.lvResults)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        val allPlants = PlantRepository.getAllPlants()
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf<String>())
        lvResults.adapter = adapter

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().lowercase()
                val results = allPlants.filter { it.name.lowercase().contains(query) }

                adapter.clear()
                if (results.isEmpty()) {
                    lvResults.visibility = android.view.View.GONE
                    tvEmpty.visibility = android.view.View.VISIBLE
                } else {
                    lvResults.visibility = android.view.View.VISIBLE
                    tvEmpty.visibility = android.view.View.GONE
                    adapter.addAll(results.map { "${it.name} - ${it.maintenanceLevel}" })
                }
                adapter.notifyDataSetChanged()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
}
