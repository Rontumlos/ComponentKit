package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Composable
fun KitRatingBar(
    rating: Int,
    onRatingChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        for (star in 1..5) {
            IconButton(onClick = { onRatingChange(star) }) {
                Icon(
                    imageVector = if (star <= rating) Icons.Filled.Star else Icons.Outlined.StarOutline,
                    contentDescription = "Rate $star of 5",
                    tint = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarPreview() {
    AppTheme(dynamicColor = false) {
        androidx.compose.material3.Surface {
            KitRatingBar(rating = 3, onRatingChange = {}, modifier = Modifier.padding(16.dp))
        }
    }
}