package com.aaron.boogleplay.ui.model

data class GameModel (
    val title: String,
    val rating: Double,
    val isFree: Boolean,
    val imagePath: String
)

/*
    GameModel("I Am Innocent", 4.4, true, "game_1"),
    GameModel("Blue Suit", 4.4, true, "game_2"),
    GameModel("Big Hunter", 4.3, true, "game_3"),
    GameModel("Real Duck", 4.5, true, "game_4"),
    GameModel("Cheating Tom 3", 10.0, true, "game_5"),
 */