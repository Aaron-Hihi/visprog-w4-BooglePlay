package com.aaron.boogleplay.ui.data

import com.aaron.boogleplay.ui.model.Category

class CategoryDataSource {
    val categoriesList: List<Category> = listOf(
        Category("TOP CHARTS"),
        Category("ACTION"),
        Category("PUZZLE"),
        Category("ADVENTURE"),
        Category("STRATEGY"),
        Category("MUSIC"),
        Category("OTHER")
    )

    fun loadCategoriesList(): List<Category> {
        return categoriesList
    }
}