package dev.anilbeesetti.nextplayer.core.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons

/** One place the app can go: Video, Audio, Photos, Playlists, Downloads. */
class SectionNavItem(
    val id: String,
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
)

val LocalSectionNav = compositionLocalOf<List<SectionNavItem>> { emptyList() }

/** The same "My Player ▾" title used on every screen, with the full list of places. */
@Composable
fun SectionTitle(appName: String, subtitle: String, currentId: String? = null) {
    var open by remember { mutableStateOf(false) }
    val items = LocalSectionNav.current
    Box {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .clickable(enabled = items.isNotEmpty()) { open = true }
                .padding(end = 8.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = appName, maxLines = 1, fontWeight = FontWeight.Bold)
                if (items.isNotEmpty()) Icon(imageVector = NextIcons.MusicDown, contentDescription = null)
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item.label) },
                    leadingIcon = { Icon(item.icon, contentDescription = null) },
                    onClick = {
                        open = false
                        if (item.id != currentId) item.onClick()
                    },
                )
            }
        }
    }
}
