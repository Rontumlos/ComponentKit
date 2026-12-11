package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun KitTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    leadingIcon: ImageVector? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = leadingIcon?.let { icon -> { Icon(icon, contentDescription = null) } },
        isError = errorMessage != null,
        supportingText = errorMessage?.let { msg -> { Text(msg) } },
        singleLine = true,
        shape = MaterialTheme.shapes.small,
        modifier = modifier.fillMaxWidth()
    )
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp)) {
                KitTextField(value = "Juan", onValueChange = {}, label = "Your name")
                KitTextField(value = "Juan", onValueChange = {}, label = "Your name", errorMessage = "Maximum 20 characters")
            }
        }
    }
}
