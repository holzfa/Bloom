package io.holzfa.bloom.debug.addons

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun SideSelector(side: String, selected: Addon?, onSelect: (Addon?) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        FilledTonalButton(onClick = { expanded = true }) { Text("$side: ${selected?.title ?: "None"} ▾") }

        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            for (addon in listOf(null) + Addons.all.filter { it.hasPanel }) {
                DropdownMenuItem(
                    text = { Text(addon?.title ?: "None") },
                    leadingIcon = { Text(if (addon == selected) "✓" else "") },
                    onClick = {
                        onSelect(addon)
                        expanded = false
                    }
                )
            }
        }
    }
}
