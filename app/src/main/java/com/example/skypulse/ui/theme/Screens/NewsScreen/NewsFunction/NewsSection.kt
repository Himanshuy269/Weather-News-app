package com.example.skypulse.ui.theme.Screens.NewsScreen.NewsFunction

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NewsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Text(
            text = "Latest News",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("News headline 1")
        Text("News headline 2")
    }
}
