package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme
import androidx.compose.ui.graphics.vector.ImageVector

enum class KitButtonStyle { Filled, Tonal, Outlined }

@Composable
fun KitButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: KitButtonStyle = KitButtonStyle.Filled,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true
) {
    val content: @Composable RowScope.() -> Unit = {
        if (leadingIcon != null) {
            Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
        }
        Text(text)
    }
    when (style) {
        KitButtonStyle.Filled -> Button(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
        KitButtonStyle.Tonal -> FilledTonalButton(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
        KitButtonStyle.Outlined -> OutlinedButton(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
    }
}

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}
