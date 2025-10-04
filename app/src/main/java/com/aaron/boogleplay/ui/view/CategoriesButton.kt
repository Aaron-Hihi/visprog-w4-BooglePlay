package com.aaron.boogleplay.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.boogleplay.ui.data.GameDataSource
import com.aaron.boogleplay.ui.theme.GreenTheme

@Composable
fun CategoriesButton (text: String, modifier: Modifier = Modifier) {
    Card (
        modifier = modifier
            .wrapContentWidth(),
        shape = RoundedCornerShape(32.dp),
        colors = CardColors(GreenTheme, Color.White, Color.Gray, Color.White)
    ) {

        // Text of the card
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(vertical = 8.dp, horizontal = 16.dp)
        )
    }
}




@Composable
@Preview(showBackground = true)
private fun CategoriesButtonPreview () {
    CategoriesButton("TOP CHARTS")
}



/* ==============================
=========== FUNCTION ============
============================== */