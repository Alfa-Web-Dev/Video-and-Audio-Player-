package dev.anilbeesetti.nextplayer

import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import androidx.compose.ui.res.stringResource
import android.content.Intent
import com.alfawebdev.myplayer.EXTRA_OPEN_MUSIC
import com.alfawebdev.myplayer.GlobalPlayer
import dev.anilbeesetti.nextplayer.core.ui.components.AppDrawer
import dev.anilbeesetti.nextplayer.settings.navigation.navigateToSettings
import dev.anilbeesetti.nextplayer.core.ui.components.LocalSectionNav
import dev.anilbeesetti.nextplayer.core.ui.components.SectionNavItem
import com.alfawebdev.myplayer.OnboardingGate
import com.alfawebdev.myplayer.MusicActions
import com.alfawebdev.myplayer.dl.downloadsNavGraph
import androidx.compose.foundation.layout.Column
import dev.anilbeesetti.nextplayer.core.ui.components.AppSearchTopBar
import com.alfawebdev.myplayer.MusicSection
import com.alfawebdev.myplayer.PhotoActions
import com.alfawebdev.myplayer.PhotosSection
import com.alfawebdev.myplayer.rememberPhotosUiState
import com.alfawebdev.myplayer.rememberMusicUiState
import dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker.HomeSection
import dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker.HomeSections
import dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker.LocalHomeSections
import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import dev.anilbeesetti.nextplayer.navigation.TopLevelFabButton
import androidx.compose.animation.scaleOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowSizeClass
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import dev.anilbeesetti.nextplayer.core.common.extensions.isTelevision
import dev.anilbeesetti.nextplayer.core.common.service.system.SystemService
import dev.anilbeesetti.nextplayer.core.media.services.MediaOperationsService
import dev.anilbeesetti.nextplayer.core.model.ThemeConfig
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.components.LocalTopLevelBottomBarVisibleSetter
import dev.anilbeesetti.nextplayer.core.ui.components.LocalTopLevelFabSetter
import dev.anilbeesetti.nextplayer.core.ui.components.TopLevelFabState
import dev.anilbeesetti.nextplayer.core.ui.components.thenIf
import dev.anilbeesetti.nextplayer.core.ui.theme.NextPlayerTheme
import dev.anilbeesetti.nextplayer.navigation.NextNavigationBar
import dev.anilbeesetti.nextplayer.navigation.NextNavigationRail
import dev.anilbeesetti.nextplayer.navigation.TopLevelDestination
import dev.anilbeesetti.nextplayer.navigation.TopLevelNavState
import dev.anilbeesetti.nextplayer.navigation.mediaNavGraph
import dev.anilbeesetti.nextplayer.navigation.moreNavGraph
import dev.anilbeesetti.nextplayer.navigation.navigationTransition
import dev.anilbeesetti.nextplayer.navigation.navigationTransitionModifier
import dev.anilbeesetti.nextplayer.navigation.networkNavGraph
import dev.anilbeesetti.nextplayer.navigation.openPlaylist
import dev.anilbeesetti.nextplayer.navigation.playlistNavGraph
import dev.anilbeesetti.nextplayer.navigation.rememberTopLevelNavState
import dev.anilbeesetti.nextplayer.navigation.settingsNavGraph
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : FragmentActivity() {

    private val mediaOperationsService: MediaOperationsService by inject()

    private val systemService: SystemService by inject()

    private val viewModel: MainViewModel by viewModel()

    private var pendingPlaylistId by mutableStateOf<Long?>(value = null)
    private var darkSystemBars = false
    private var openMusic by mutableStateOf(value = false)
    private var requestedSection by mutableStateOf<String?>(null)

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        openMusic = intent.getBooleanExtra(EXTRA_OPEN_MUSIC, false)
        pendingPlaylistId = PlaylistShortcut.playlistId(intent = intent)
    }

    @OptIn(ExperimentalPermissionsApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            openMusic = intent.getBooleanExtra(EXTRA_OPEN_MUSIC, false)
            pendingPlaylistId = PlaylistShortcut.playlistId(intent = intent)
        }
        systemService.initialize(activity = this@MainActivity)
        mediaOperationsService.initialize(activity = this@MainActivity)

        installSplashScreen().setKeepOnScreenCondition {
            viewModel.state.value is MainActivityUiState.Loading
        }

        darkSystemBars = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK ==
            Configuration.UI_MODE_NIGHT_YES
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                lightScrim = Color.TRANSPARENT,
                darkScrim = Color.TRANSPARENT,
                detectDarkMode = { darkSystemBars },
            ),
            navigationBarStyle = SystemBarStyle.auto(
                lightScrim = Color.TRANSPARENT,
                darkScrim = Color.TRANSPARENT,
                detectDarkMode = { darkSystemBars },
            ),
        )

        setContent {
            val state by viewModel.state.collectAsStateWithLifecycle()
            val shouldUseDarkTheme = shouldUseDarkTheme(state = state)

            LaunchedEffect(key1 = shouldUseDarkTheme) {
                darkSystemBars = shouldUseDarkTheme
                WindowCompat.getInsetsController(
                    window,
                    window.decorView,
                ).apply {
                    isAppearanceLightStatusBars = !shouldUseDarkTheme
                    isAppearanceLightNavigationBars = !shouldUseDarkTheme
                }
            }

            NextPlayerTheme(
                darkTheme = shouldUseDarkTheme,
                highContrastDarkTheme = shouldUseHighContrastDarkTheme(state = state),
                dynamicColor = shouldUseDynamicTheming(state = state),
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                ) {
                    val navState = rememberTopLevelNavState()
                    OnboardingGate()

                    LaunchedEffect(key1 = openMusic, key2 = requestedSection) {
                        if (openMusic || requestedSection != null) {
                            navState.switchTo(TopLevelDestination.MEDIA.route)
                            val stack = navState.currentStack
                            while (stack.size > 1) stack.removeAt(stack.lastIndex)
                        }
                    }

                    LaunchedEffect(key1 = pendingPlaylistId) {
                        pendingPlaylistId?.let { playlistId ->
                            navState.openPlaylist(playlistId = playlistId)
                            pendingPlaylistId = null
                        }
                    }

                    val musicUi = rememberMusicUiState()
                    val photosUi = rememberPhotosUiState()
                    val audioLabel = stringResource(dev.anilbeesetti.nextplayer.core.ui.R.string.audio)
                    val mediaStack = navState.backStacks.getValue(TopLevelDestination.MEDIA.route)
                    val playlistStack = navState.backStacks.getValue(
                        TopLevelDestination.PLAYLISTS.route,
                    )
                    val downloadsStack = navState.backStacks.getValue(
                        TopLevelDestination.DOWNLOADS.route,
                    )
                    val moreStack = navState.backStacks.getValue(TopLevelDestination.MORE.route)

                    val provider = entryProvider {
                        mediaNavGraph(
                            context = this@MainActivity,
                            backStack = mediaStack,
                        )
                        playlistNavGraph(
                            context = this@MainActivity,
                            backStack = playlistStack,
                        )
                        downloadsNavGraph()
                        moreNavGraph(
                            context = this@MainActivity,
                            backStack = moreStack,
                        )
                        settingsNavGraph(backStack = navState.currentStack)
                    }

                    val navItems = listOf(
                        SectionNavItem("home", "Home", NextIcons.Home) { requestedSection = "home" },
                        SectionNavItem("video", "Video", NextIcons.Player) {
                            requestedSection = "video"
                        },
                        SectionNavItem("audio", "Audio", NextIcons.Audio) { requestedSection = "audio" },
                        SectionNavItem("photos", "Photos", NextIcons.PhotoSection) { requestedSection = "photos" },
                        SectionNavItem("downloads", "Downloader", NextIcons.Download) {
                            navState.switchTo(TopLevelDestination.DOWNLOADS.route)
                        },
                        SectionNavItem("playlists", "Playlists", NextIcons.Playlist) {
                            navState.switchTo(TopLevelDestination.PLAYLISTS.route)
                        },
                    )
                    val settingsItem = SectionNavItem("settings", "Settings", NextIcons.Settings) {
                        navState.currentStack.navigateToSettings()
                    }
                    val homePrefs = remember { getSharedPreferences("home", MODE_PRIVATE) }
                    val dest = navState.destinations[navState.selectedIndex]
                    val selected = when (dest) {
                        TopLevelDestination.PLAYLISTS -> "playlists"
                        TopLevelDestination.DOWNLOADS -> "downloads"
                        else -> requestedSection ?: homePrefs.getString("section", "home") ?: "home"
                    }
                    AppDrawer(
                        appName = stringResource(dev.anilbeesetti.nextplayer.core.ui.R.string.app_name),
                        sections = navItems,
                        extras = emptyList(),
                        selectedId = { selected },
                        enabled = navState.currentStack.size <= 1,
                    ) {
                    val topLevelFabStates =
                        remember { mutableStateMapOf<String, TopLevelFabState>() }
                    var showTopLevelBottomBar by remember { mutableStateOf(value = true) }
                    val showBar = showTopLevelBottomBar && navState.currentStack.size <= 1
                    Box(Modifier.fillMaxSize()) {
                    NavigationLayout(
                        state = navState,
                        fabStates = topLevelFabStates,
                        showBottomBar = showTopLevelBottomBar,
                    ) { layoutPaddingValues ->
                        val railPadding = layoutPaddingValues.calculateStartPadding(
                            LocalLayoutDirection.current,
                        )
                        val navigationInsetsDecorator = remember(
                            navState,
                            railPadding,
                        ) {
                            NavEntryDecorator<NavKey> { entry ->
                                // Reserve rail space per entry without resizing the animated display.
                                Box(
                                    navState.navigationTransitionModifier(entry).thenIf(
                                        navState.topLevelContentKeys.contains(entry.contentKey),
                                    ) {
                                        padding(start = railPadding)
                                            .consumeWindowInsets(
                                                WindowInsets.displayCutout.only(
                                                    WindowInsetsSides.Start,
                                                ),
                                            )
                                    },
                                ) { entry.Content() }
                            }
                        }
                        CompositionLocalProvider(
                            LocalHomeSections provides HomeSections(
                                extras = listOf(
                                    HomeSection(
                                        id = "home",
                                        label = "Home",
                                        icon = NextIcons.Home,
                                        actions = {
                                            androidx.compose.material3.IconButton(onClick = settingsItem.onClick) {
                                                androidx.compose.material3.Icon(NextIcons.Settings, contentDescription = "Settings")
                                            }
                                        },
                                        content = {
                                            com.alfawebdev.myplayer.HomeHub { target ->
                                                navItems.firstOrNull { it.id == target }?.onClick?.invoke()
                                            }
                                        },
                                    ),
                                    HomeSection(
                                        id = "audio",
                                        label = audioLabel,
                                        icon = NextIcons.Audio,
                                        searchBar = if (musicUi.searching) {
                                            {
                                                AppSearchTopBar(
                                                    query = musicUi.query,
                                                    onQueryChange = { musicUi.query = it },
                                                    placeholder = "Search songs, albums and artists",
                                                    onBack = {
                                                        musicUi.searching = false
                                                        musicUi.query = ""
                                                    },
                                                )
                                            }
                                        } else {
                                            null
                                        },
                                        actions = { MusicActions(musicUi) },
                                        content = {
                                            Box(Modifier.fillMaxSize()) {
                                                MusicSection(musicUi)
                                                Box(Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 84.dp)) { GlobalPlayer() }
                                            }
                                        },
                                    ),
                                    HomeSection(
                                        id = "photos",
                                        label = "Photos",
                                        icon = NextIcons.PhotoSection,
                                        searchBar = if (photosUi.searching) {
                                            {
                                                AppSearchTopBar(
                                                    query = photosUi.query,
                                                    onQueryChange = { photosUi.query = it },
                                                    placeholder = "Search photos and albums",
                                                    onBack = {
                                                        photosUi.searching = false
                                                        photosUi.query = ""
                                                    },
                                                )
                                            }
                                        } else {
                                            null
                                        },
                                        actions = { PhotoActions(photosUi) },
                                        content = { PhotosSection(photosUi) },
                                    ),
                                ),
                                requested = requestedSection ?: if (openMusic) "audio" else null,
                                onRequestHandled = {
                                    openMusic = false
                                    requestedSection = null
                                },
                            ),
                            LocalSectionNav provides (navItems + settingsItem),
                            LocalNavigationBottomPadding provides
                                (layoutPaddingValues.calculateBottomPadding() + if (showBar) 88.dp else 0.dp),
                            LocalTopLevelBottomBarVisibleSetter provides
                                { showTopLevelBottomBar = it },
                            LocalTopLevelFabSetter provides { key, state ->
                                if (state == null) {
                                    topLevelFabStates.remove(key = key)
                                } else {
                                    topLevelFabStates[key] = state
                                }
                            },
                        ) {
                            NavDisplay(
                                entries = navState.rememberEntries(
                                    entryProvider = provider,
                                    entryDecorator = navigationInsetsDecorator,
                                ),
                                onBack = { navState.goBack() },
                                transitionSpec = {
                                    navState.navigationTransition(
                                        initialState = initialState,
                                        targetState = targetState,
                                    )
                                },
                                popTransitionSpec = {
                                    navState.navigationTransition(
                                        initialState = initialState,
                                        targetState = targetState,
                                    )
                                },
                                predictivePopTransitionSpec = {
                                    navState.navigationTransition(
                                        initialState = initialState,
                                        targetState = targetState,
                                        isPredictive = true,
                                    )
                                },
                            )
                        }
                    }
                    androidx.compose.animation.AnimatedVisibility(
                        visible = showBar,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = androidx.compose.animation.slideInVertically { it } + androidx.compose.animation.fadeIn(),
                        exit = androidx.compose.animation.slideOutVertically { it } + androidx.compose.animation.fadeOut(),
                    ) {
                        dev.anilbeesetti.nextplayer.core.ui.components.FloatingNavBar(
                            items = navItems.filter { it.id in setOf("home", "video", "audio", "photos", "downloads") },
                            selectedId = selected,
                        )
                    }
                    }
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationLayout(
    modifier: Modifier = Modifier,
    state: TopLevelNavState,
    fabStates: SnapshotStateMap<String, TopLevelFabState>,
    showBottomBar: Boolean,
    windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass,
    content: @Composable (PaddingValues) -> Unit,
) {
    val isTv = LocalContext.current.isTelevision
    val density = LocalDensity.current
    var railWidth by remember(density) { mutableStateOf(0.dp) }
    val contentFocusRequester = remember { FocusRequester() }
    val fabFocusRequester = remember { FocusRequester() }
    val showNavRail = windowSizeClass.isWidthAtLeastBreakpoint(
        WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND,
    )
    val showNavigation =
        state.currentStack.lastOrNull()?.let { state.topLevelContentKeys.contains(element = it) } ==
            true
    val selectedFabState = state.destinations[state.selectedIndex].fabKey?.let(
        block = fabStates::get,
    )
    var displayedFabState by remember { mutableStateOf<TopLevelFabState?>(value = null) }
    LaunchedEffect(key1 = selectedFabState) { displayedFabState = selectedFabState }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = modifier,
            bottomBar = {
                Column {
                    AnimatedVisibility(
                        // Phones navigate from the title menu; only wide screens keep a bar.
                        visible = showNavRail && showNavigation && showBottomBar,
                        enter = fadeIn() + slideInVertically { it },
                        exit = fadeOut() + slideOutVertically { it },
                    ) {
                        NextNavigationBar(
                            state = state,
                            fabState = displayedFabState,
                            contentFocusRequester = contentFocusRequester,
                            fabFocusRequester = fabFocusRequester,
                            showFabOnly = showNavRail,
                        )
                    }
                }
            },
            floatingActionButton = {
                AnimatedVisibility(
                    visible = !showNavRail && showNavigation && showBottomBar && displayedFabState != null,
                    enter = fadeIn() + scaleIn(),
                    exit = fadeOut() + scaleOut(),
                ) {
                    displayedFabState?.let { fab ->
                        TopLevelFabButton(fab, contentFocusRequester, fabFocusRequester)
                    }
                }
            },
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            contentWindowInsets = WindowInsets(0.dp),
            content = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .thenIf(condition = isTv) {
                            // The FAB sits outside screen content, whose full-height focus groups
                            // overlap it. Enter the content explicitly instead of searching the rail.
                            focusRequester(focusRequester = contentFocusRequester)
                                .focusProperties {
                                    onExit = {
                                        if (requestedFocusDirection == FocusDirection.Down &&
                                            showNavigation && showBottomBar &&
                                            displayedFabState != null
                                        ) {
                                            fabFocusRequester.requestFocus()
                                        }
                                    }
                                }
                                .focusGroup()
                        },
                ) {
                    val fabRoom by animateDpAsState(
                        targetValue = if (!showNavRail && showBottomBar && displayedFabState != null && state.destinations[state.selectedIndex] != TopLevelDestination.DOWNLOADS) 80.dp else 0.dp,
                        label = "fab_room",
                    )
                    content(
                        PaddingValues(
                            start = if (showNavRail) railWidth else 0.dp,
                            bottom = it.calculateBottomPadding() + fabRoom,
                        ),
                    )
                }
            },
        )
        AnimatedVisibility(
            visible = showNavRail && showNavigation,
            enter = fadeIn() + expandHorizontally(expandFrom = Alignment.Start),
            exit = fadeOut() + shrinkHorizontally(shrinkTowards = Alignment.Start),
        ) {
            NextNavigationRail(
                state = state,
                modifier = Modifier.onSizeChanged {
                    railWidth =
                        with(receiver = density) { it.width.toDp() }
                },
            )
        }
    }
}

/**
 * Returns `true` if dark theme should be used, as a function of the [state] and the
 * current system context.
 */
@Composable
fun shouldUseDarkTheme(state: MainActivityUiState): Boolean = when (state) {
    MainActivityUiState.Loading -> isSystemInDarkTheme()

    is MainActivityUiState.Success -> when (state.preferences.themeConfig) {
        ThemeConfig.SYSTEM -> isSystemInDarkTheme()
        ThemeConfig.OFF -> false
        ThemeConfig.ON -> true
    }
}

@Composable
fun shouldUseHighContrastDarkTheme(state: MainActivityUiState): Boolean = when (state) {
    MainActivityUiState.Loading -> false
    is MainActivityUiState.Success -> state.preferences.useHighContrastDarkTheme
}

/**
 * Returns `true` if the dynamic color is disabled, as a function of the [state].
 */
@Composable
fun shouldUseDynamicTheming(state: MainActivityUiState): Boolean = when (state) {
    MainActivityUiState.Loading -> false
    is MainActivityUiState.Success -> state.preferences.useDynamicColors
}
