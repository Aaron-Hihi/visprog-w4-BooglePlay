package com.aaron.boogleplay.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.boogleplay.ui.data.CategoryDataSource
import com.aaron.boogleplay.ui.data.GameDataSource
import com.aaron.boogleplay.ui.theme.GreenTheme

@Composable
fun BoogleView() {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Data from game
    val gameDataSource = GameDataSource()
    val recommendedGameList = gameDataSource.loadRecommendedGames()
    val newAndUpdatedGameList = gameDataSource.loadNewGames()
    val popularGameList = gameDataSource.loadPopularGames()

    // Data from categories
    val categoryDataSource = CategoryDataSource()
    val categoryList = categoryDataSource.loadCategoriesList()

    // Text field
    var searchBar by rememberSaveable { mutableStateOf("") }

    // Tab selection
    var selectedTab by rememberSaveable { mutableStateOf(Tab.APPS_GAMES) }

    // Scroll state
    val gameScrollState = rememberScrollState()

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    // STYLES

    // COLORS

    // LAYOUT
    /*
    Apps & games can be switched -> clickable
    top charts and cards scrolled horizontally
    screen scrolled vertically
     */


    // Game Selection Background
    Box(
        modifier = Modifier
            .background(
                color = Color.White
            )
    ) {

        // SECTION 1 - TOP BAR
        // Top Bar Layout
        Column {

            // Background
            Box(
                modifier = Modifier
                    .shadow(
                        elevation = 4.dp,
                    )
                    .background(
                        color = GreenTheme
                    )
            ) {

                // Layout for 1st section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp),
                    verticalArrangement = Arrangement.spacedBy(
                        space = 8.dp, alignment = Alignment.CenterVertically
                    )
                ) {

                    // Search bar
                    TextField(
                        value = searchBar,
                        onValueChange = { searchBar = it },
                        modifier = Modifier.fillMaxWidth()
                            .padding(horizontal = 8.dp),

                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.White,
                            unfocusedIndicatorColor = Color.White
                        ),

                        // Text
                        placeholder = {
                            Text(
                                text = "Boogle Play",
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray,
                                style = MaterialTheme.typography.titleLarge
                            )
                        },
                        textStyle = MaterialTheme.typography.titleLarge,
                        maxLines = 1,


                        // Icons
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                tint = Color.Gray,
                                contentDescription = "Menu"
                            )
                        },
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                tint = Color.Gray,
                                contentDescription = "Microphone"
                            )
                        }
                    )

                    // Switcher between apps & games and movies, music, books
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(72.dp)
                    ) {
                        // Row for each tab
                        Row(
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // Apps & Games
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .clickable(
                                        onClick = {
                                            selectedTab = Tab.APPS_GAMES
                                        }
                                    ),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "APPS & GAMES",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                )
                            }

                            // Movies, Music, Books
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .clickable(
                                        onClick = {
                                            selectedTab = Tab.MOVIES_MUSIC_BOOKS
                                        }
                                    ),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "MOVIES, MUSIC, BOOKS",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }

                        // Indicator
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight(),
                            verticalAlignment = Alignment.Bottom
                        ) {

                            // Left
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(3.dp)
                                    .background(
                                        color = if (selectedTab == Tab.APPS_GAMES) Color.White
                                        else Color.Transparent
                                    )
                            )

                            // Right
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(3.dp)
                                    .background(
                                        color = if (selectedTab == Tab.MOVIES_MUSIC_BOOKS) Color.White
                                        else Color.Transparent
                                    )
                            )
                        }
                    }
                }
            }

            // SECTION 2 - GAME SELECTION
            // Game selection
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(gameScrollState)
                    .padding(start = 8.dp, end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(
                    space = 12.dp,
                    alignment = Alignment.CenterVertically
                ),

                ) {

                // Category scroll
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(categoryList) { category ->
                        CategoriesButton(
                            category.text,
                            modifier = Modifier
                                .padding(vertical = 12.dp)
                        )
                    }
                }

                // Games
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Recommended for You
                    GameList("Recommended for You", recommendedGameList)

                    // New & Updated Games
                    GameList("New & Updated Games", newAndUpdatedGameList)

                    // Popular Games
                    GameList("Popular Games", popularGameList)
                }
            }
        }
    }
}

@Preview (showSystemUi = true, showBackground = true)
@Composable
fun BooglePlayPreview() {
    BoogleView()
}



/* ==============================
   =========== ENUMS ============
   ============================== */
enum class Tab {
    APPS_GAMES,
    MOVIES_MUSIC_BOOKS
}

/* ==============================
   ========= FUNCTIONS ==========
   ============================== */