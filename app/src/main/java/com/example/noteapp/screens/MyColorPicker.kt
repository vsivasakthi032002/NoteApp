package com.example.noteapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt

@Composable
fun MyColorPicker(selectedColor: Color, onColorSelected: (Color) -> Unit){
    val colorsList = listOf(
        Color("#C3C7F4".toColorInt()),
        Color("#C8A8E9".toColorInt()),
        Color("#E3AADD".toColorInt()),
        Color("#F6BCBA".toColorInt()),
        Color("#6B9080".toColorInt()),
        Color("#FFB7C3".toColorInt()),
        Color("#EEC6CA".toColorInt()),
        Color("#DED6D1".toColorInt()),
        Color("#FFF48B".toColorInt()),
        Color("#A4C3B2".toColorInt()),
        Color("#DAF5A1".toColorInt()),
        Color("#FED9B7".toColorInt())
    )

    LazyRow(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier.padding(8.dp).fillMaxWidth()
    ) {
        items(colorsList) {
            Box(modifier = Modifier.size(40.dp)
                .padding(4.dp)
                .clip(CircleShape)
                .background(color = it)
                .border(
                    width = if (it == selectedColor) 4.dp else 0.dp,
                    color = if (it == selectedColor) Color.Black else Color.Transparent,
                    shape = CircleShape
                )
                .clickable{
                    onColorSelected(it)
                }
            ) {  }
        }
    }

}