package com.aaron.boogleplay.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aaron.boogleplay.ui.data.GameDataSource
import com.aaron.boogleplay.ui.model.GameModel
import com.aaron.boogleplay.ui.theme.GreenTheme

@Composable
fun GameList (sectionTitle: String, gameList: List<GameModel>, modifier: Modifier = Modifier) {
    // White background
    Box (
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp
            )
            .background(
                color = Color.White
            )
    ) {

        // Layout
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy (space = 12.dp),
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {

            // Title + more
            Row (
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
            ) {

                // Section title
                Text(
                    text = sectionTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                // More
                Text(
                    text = "MORE",
                    style = MaterialTheme.typography.titleLarge,
                    color = GreenTheme,
                    fontWeight = FontWeight.Bold
                )
            }

            // GameCard row
            LazyRow (
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(gameList) { game ->
                    GameCard(game)
                }
            }
        }
    }
}




@Composable
@Preview(showBackground = true)
private fun GameListPreview () {
    val gms = GameDataSource()
    val listOfGame: List<GameModel> = gms.loadRecommendedGames()
    GameList("Recommended for You", listOfGame)
}



/* ==============================
=========== FUNCTION ============
============================== */
