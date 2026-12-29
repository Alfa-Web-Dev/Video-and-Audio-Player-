package dev.anilbeesetti.nextplayer.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import dev.anilbeesetti.nextplayer.core.ui.R
import kotlinx.coroutines.launch

val LocalOpenDrawer = compositionLocalOf<() -> Unit> { {} }

/** Slide-in menu: apps sections on top, then Settings. Opened from the menu icon in every header. */
@Composable
fun AppDrawer(
    appName: String,
    sections: List<SectionNavItem>,
    extras: List<SectionNavItem>,
    selectedId: () -> String,
    enabled: Boolean = true,
    content: @Composable () -> Unit,
) {
    val state = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    CompositionLocalProvider(LocalOpenDrawer provides { scope.launch { state.open() } }) {
        ModalNavigationDrawer(
            drawerState = state,
            gesturesEnabled = enabled,
            drawerContent = {
                ModalDrawerSheet(
                    modifier = Modifier.width(280.dp),
                    drawerContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ) {
                    Row(
                        Modifier.statusBarsPadding().padding(start = 28.dp, top = 24.dp, bottom = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Image(painterResource(R.drawable.ic_logo), contentDescription = null, modifier = Modifier.size(44.dp))
                        Column {
                            Text(appName, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                            Text("Video · Audio · Photos", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    val current = selectedId()
                    Column(Modifier.padding(horizontal = 12.dp)) {
                        sections.forEach { item ->
                            NavigationDrawerItem(
                                modifier = Modifier.height(48.dp),
                                label = { Text(item.label, style = MaterialTheme.typography.labelLarge) },
                                icon = { Icon(item.icon, contentDescription = null, modifier = Modifier.size(22.dp)) },
                                selected = item.id == current,
                                onClick = {
                                    scope.launch { state.close() }
                                    if (item.id != current) item.onClick()
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                ),
                            )
                        }
                        HorizontalDivider(Modifier.fillMaxWidth().padding(vertical = 12.dp, horizontal = 16.dp))
                        extras.forEach { item ->
                            NavigationDrawerItem(
                                label = { Text(item.label) },
                                icon = { Icon(item.icon, contentDescription = null) },
                                selected = false,
                                onClick = {
                                    scope.launch { state.close() }
                                    item.onClick()
                                },
                            )
                        }
                    }
                }
            },
            content = content,
        )
    }
}
