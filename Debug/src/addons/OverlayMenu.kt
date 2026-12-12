package addons

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun OverlayMenu(modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier) {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Outlined.Settings, contentDescription = "Menu")
        }


        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            for (addon in Addons.all) {
                for (setting in addon.editorSettings) {
                    DropdownMenuItem(
                        text = { Text("${addon.title}: ${setting.label}") },
                        leadingIcon = { Text(if (setting.enabled) "✓" else "") },
                        onClick = { setting.enabled = !setting.enabled }
                    )
                }
            }
        }
    }
}
