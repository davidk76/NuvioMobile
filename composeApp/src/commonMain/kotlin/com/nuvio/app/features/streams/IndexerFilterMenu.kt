package com.nuvio.app.features.streams

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/**
 * Filters the current stream results by the indexer supplied by the add-on.
 * The options are built from the results, so new Prowlarr indexers appear automatically.
 */
@Composable
internal fun IndexerFilterMenu(
    indexers: List<String>,
    selectedIndexer: String?,
    onSelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (indexers.isEmpty()) return

    var expanded by remember { mutableStateOf(false) }
    Box(modifier = modifier) {
        TextButton(onClick = { expanded = true }) {
            Text(
                text = selectedIndexer?.let { "Indexeur : $it" } ?: "Tous les indexeurs",
                color = MaterialTheme.colorScheme.primary,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            DropdownMenuItem(
                text = { Text("Tous les indexeurs") },
                onClick = {
                    onSelected(null)
                    expanded = false
                },
            )
            indexers.forEach { indexer ->
                DropdownMenuItem(
                    text = { Text(indexer) },
                    onClick = {
                        onSelected(indexer)
                        expanded = false
                    },
                )
            }
        }
    }
}
