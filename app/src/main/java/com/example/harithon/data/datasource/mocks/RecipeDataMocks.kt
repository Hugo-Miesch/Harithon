package com.example.harithon.data.datasource.mocks

import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.RecipeComment

object RecipeDataMocks {
    val recipes = listOf(
        Recipe(
            id = 1,
            title = "Risotto citron basilic",
            author = "Luca",
            category = "Italien",
            durationMinutes = 35,
            difficulty = "Moyen",
            ingredients = listOf("Riz arborio", "Bouillon", "Citron", "Basilic", "Parmesan"),
            steps = listOf(
                "Faire nacrer le riz avec un filet d'huile.",
                "Ajouter le bouillon petit a petit.",
                "Finir avec citron, basilic et parmesan."
            ),
            rating = 4.8f,
            reviewsCount = 42,
            views = 320,
            comments = listOf(
                RecipeComment("Ines", "Tres frais, parfait le soir.", 5),
                RecipeComment("Leo", "J'ajoute un peu plus de citron.", 4)
            )
        ),
        Recipe(
            id = 2,
            title = "Tacos poulet maison",
            author = "Luca",
            category = "Street food",
            durationMinutes = 25,
            difficulty = "Facile",
            ingredients = listOf("Tortillas", "Poulet", "Avocat", "Tomate", "Epices"),
            steps = listOf(
                "Cuire le poulet avec les epices.",
                "Preparer les legumes.",
                "Garnir les tortillas et servir chaud."
            ),
            rating = 4.6f,
            reviewsCount = 37,
            views = 410,
            comments = listOf(RecipeComment("Samy", "Simple et efficace.", 5))
        ),
        Recipe(
            id = 3,
            title = "Fondant chocolat coeur coulant",
            author = "Yanis",
            category = "Dessert",
            durationMinutes = 18,
            difficulty = "Facile",
            ingredients = listOf("Chocolat noir", "Beurre", "Oeufs", "Sucre", "Farine"),
            steps = listOf(
                "Faire fondre chocolat et beurre.",
                "Ajouter oeufs, sucre et farine.",
                "Cuire 8 minutes pour garder le coeur coulant."
            ),
            rating = 4.9f,
            reviewsCount = 64,
            views = 520,
            comments = listOf(
                RecipeComment("Camille", "Le dessert qui marche toujours.", 5),
                RecipeComment("Adam", "Temps de cuisson nickel.", 5)
            )
        )
    )
}
