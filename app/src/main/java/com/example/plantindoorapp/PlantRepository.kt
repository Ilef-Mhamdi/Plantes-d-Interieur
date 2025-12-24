package com.example.plantindoorapp

object PlantRepository {
    private val plants = mutableListOf(
        // ⚠️ Remplace les drawables par TES images (voir Étape 3)
        Plant(1, "Pothos", "Plante grimpante très facile d'entretien. Tolère l'ombre et l'oubli d'arrosage.", "Facile", R.drawable.pothos),
        Plant(2, "Ficus Lyrata", "Plante décorative imposante. Besoin de lumière vive indirecte.", "Moyen", R.drawable.ficus),
        Plant(3, "Monstera Deliciosa", "Plante tropicale très populaire. Feuilles découpées.", "Facile", R.drawable.monstera),
        Plant(4, "ZZ Plant", "Très résistante à la sécheresse. Idéale pour débutants.", "Facile", R.drawable.zzplant),
        Plant(5, "Peace Lily", "Jolies fleurs blanches. Aime l'humidité et l'ombre.", "Moyen", R.drawable.peacelily),
        Plant(6, "Snake Plant", "Purifie l'air. Très robuste et décorative.", "Facile", R.drawable.sansevieria)
    )

    fun getAllPlants(): List<Plant> = plants.toList()

    fun getFavoritePlants(): List<Plant> = plants.filter { it.isFavorite }

    fun addPlant(plant: Plant) {
        plants.add(
            plant.copy(
                id = plants.size + 1,
                imageResId = plant.imageResId.takeIf { it != 0 } ?: R.drawable.placeholder_plant
            )
        )
    }

    /**
     * Bascule le favori et retourne le NOUVEAU statut (true = en favoris).
     */
    fun toggleFavorite(id: Int): Boolean {
        val p = plants.find { it.id == id } ?: return false
        p.isFavorite = !p.isFavorite
        return p.isFavorite
    }
}
