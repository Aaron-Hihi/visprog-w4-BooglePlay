package com.aaron.boogleplay.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import com.aaron.boogleplay.ui.theme.RedTheme

@Composable
fun GameCard (game: GameModel, modifier: Modifier = Modifier) {
//    // TEXT STYLES
//    val titleStyle = TextStyle (
//        fontSize = 32.sp,
//        fontWeight = FontWeight.Bold,
//        color = Color.Black
//    )


    Card (
        modifier = modifier
            .width(160.dp)
            .padding(8.dp),
        //shape = RoundedCornerShape(16.dp),
        //elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardColors(Color.White, Color.Black, Color.White, Color.Black)
    ) {

        // Layout of the card
        Column (
            //modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(space = 12.dp)
        ) {
            // Image
            Image (
                painter = painterResource(imageNameToResId(game.imagePath)),
                contentDescription = game.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(shape = RoundedCornerShape(16.dp))
            )

            // Title and menu section
            Row (
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {

                // Title of game
                Text (
                    text = game.title,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                )

                // Vertical dots (menu)
                Icon (
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More",
                )
            }

            // Rating and price section
            Row (
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Rating
                Row (
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Number
                    Text (
                        text = game.rating.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Gray
                    )

                    // Star Icon
                    Icon (
                        imageVector = Icons.Default.Star,
                        contentDescription = "Stars",
                        tint = Color.Gray
                    )
                }

                // isFree or paid
                Text (
                    text = if(game.isFree) "FREE"
                        else "PAID",
                    style = MaterialTheme.typography.titleLarge,
                    color = if (game.isFree) GreenTheme
                        else RedTheme
                )

            }
        }



        //

    }
}




@Composable
@Preview(showBackground = true)
private fun GameCardPreview () {
    val gms = GameDataSource()
    GameCard (game = gms.loadRecommendedGames()[0])
}



/* ==============================
=========== FUNCTION ============
============================== */

@Composable
fun imageNameToResId (imagePath: String): Int {
    val context = LocalContext.current
    val imageId = remember (imagePath) {
        context.resources.getIdentifier(
            imagePath,
            "drawable",
            context.packageName
        )
    }

    return imageId
}