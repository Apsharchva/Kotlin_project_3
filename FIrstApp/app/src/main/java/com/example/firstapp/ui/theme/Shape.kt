package com.example.firstapp.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    small = RoundedCornerShape(50.dp),
    medium = RoundedCornerShape(
        topStart = 10.dp,
        topEnd = 40.dp,
        bottomStart = 40.dp,
        bottomEnd = 12.dp
    ),
    large = RoundedCornerShape(
        topStart = 28.dp,
        topEnd = 4.dp,
        bottomStart = 4.dp,
        bottomEnd = 28.dp
    )
)