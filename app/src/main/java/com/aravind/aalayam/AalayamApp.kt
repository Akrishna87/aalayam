package com.aravind.aalayam

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.LinkedHashSet
import java.util.Locale

// ---------- Premium palette: deep maroon, warm ivory, restrained saffron/gold ----------
private val MaroonDeep = Color(0xFF3E0A13)
private val Maroon = Color(0xFF5C141C)
private val MaroonSoft = Color(0xFF7A2430)
private val Saffron = Color(0xFFD96C1E)
private val SaffronSoft = Color(0xFFF0A04B)
private val Gold = Color(0xFFB8862B)
private val Ivory = Color(0xFFFBF6EC)
private val Ink = Color(0xFF2B1A12)

private val LightColors = lightColorScheme(
    primary = Maroon, onPrimary = Color(0xFFFFF3E0),
    primaryContainer = Color(0xFFF6DFC8), onPrimaryContainer = MaroonDeep,
    secondary = Saffron, onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE9D2), onSecondaryContainer = Color(0xFF6B3205),
    tertiary = Gold, onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF3E5C3), onTertiaryContainer = Color(0xFF4D3605),
    background = Ivory, onBackground = Ink,
    surface = Color(0xFFFFFDF8), onSurface = Ink,
    surfaceVariant = Color(0xFFF3E7D3), onSurfaceVariant = Color(0xFF6E5138),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFFFBF2),
    surfaceContainer = Color(0xFFF8EFE0),
    surfaceContainerHigh = Color(0xFFF2E4CC),
    outline = Color(0xFFCDB493), outlineVariant = Color(0xFFE7D8BE),
    error = Color(0xFFA62B25), onError = Color.White
)

// Dark theme designed on its own terms: deep plum-brown, warm cream text,
// saffron/gold accents — not an inversion of the light palette.
private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB59A), onPrimary = Color(0xFF4A0E14),
    primaryContainer = Color(0xFF5C1F28), onPrimaryContainer = Color(0xFFFFD9C4),
    secondary = Color(0xFFF0A04B), onSecondary = Color(0xFF3D1E00),
    secondaryContainer = Color(0xFF54300F), onSecondaryContainer = Color(0xFFFFDFB8),
    tertiary = Color(0xFFE3BE78), onTertiary = Color(0xFF3A2A05),
    tertiaryContainer = Color(0xFF4A3A14), onTertiaryContainer = Color(0xFFF3E0B0),
    background = Color(0xFF140D0F), onBackground = Color(0xFFF3E7DA),
    surface = Color(0xFF211619), onSurface = Color(0xFFF3E7DA),
    surfaceVariant = Color(0xFF2E2126), onSurfaceVariant = Color(0xFFD3BBA6),
    surfaceContainerLowest = Color(0xFF100A0C),
    surfaceContainerLow = Color(0xFF1C1215),
    surfaceContainer = Color(0xFF24181C),
    surfaceContainerHigh = Color(0xFF2E2126),
    outline = Color(0xFF7A5F52), outlineVariant = Color(0xFF453239),
    error = Color(0xFFFFB4A8), onError = Color(0xFF5F1410)
)


// ---------- Appearance (v2.3): skins / tint / modes, modelled on Sievr ----------
// Sievr offers 12 app-colour skins with a light/strong background tint,
// light/dark/pure-black modes, font and text-size choices, all persisted.
// Aalayam keeps its maroon as the default skin and adds a custom hue colour.
@Immutable
private data class AppearanceState(
    val mode: String = Appearance.MODE_SYSTEM,
    val skin: Long = 0L,
    val tint: Int = 1,
    val font: String = "aalayam",
    val fontScale: Float = 1f
)

private fun loadAppearance(prefs: android.content.SharedPreferences) = AppearanceState(
    mode = Appearance.validMode(prefs.getString(Appearance.KEY_MODE, Appearance.MODE_SYSTEM)),
    skin = Appearance.validSkin(prefs.getLong(Appearance.KEY_SKIN, 0L)),
    tint = Appearance.clampTint(prefs.getInt(Appearance.KEY_TINT, 1)),
    font = Appearance.validFont(prefs.getString(Appearance.KEY_FONT, "aalayam")),
    fontScale = Appearance.clampFontScale(prefs.getFloat(Appearance.KEY_FONT_SCALE, 1f))
)

private fun saveAppearance(prefs: android.content.SharedPreferences, a: AppearanceState) {
    prefs.edit()
        .putString(Appearance.KEY_MODE, a.mode)
        .putLong(Appearance.KEY_SKIN, a.skin)
        .putInt(Appearance.KEY_TINT, a.tint)
        .putString(Appearance.KEY_FONT, a.font)
        .putFloat(Appearance.KEY_FONT_SCALE, a.fontScale)
        .apply()
}

/** Hero gradient for the current skin; default keeps the maroon hero. */
private val LocalHeroGradient = staticCompositionLocalOf {
    listOf(MaroonDeep, Maroon, Color(0xFF8A3324), Color(0xFFB85A1E))
}

private fun heroGradientFor(skin: Long): List<Color> {
    if (skin == 0L) return listOf(MaroonDeep, Maroon, Color(0xFF8A3324), Color(0xFFB85A1E))
    val c = Color(skin)
    return listOf(
        lerp(c, Color.Black, 0.45f), lerp(c, Color.Black, 0.22f),
        c, lerp(c, Color(0xFFF0A04B), 0.35f)
    )
}

/**
 * Base scheme recoloured around a skin accent (Sievr's approach): the accent
 * becomes primary/buttons/chips and, with tint 1 (light) or 2 (strong), the
 * backgrounds and cards take on a wash of it. Status colours stay their own.
 */
private fun skinned(base: ColorScheme, c: Color, tint: Int): ColorScheme {
    val dark = base.surface.luminance() < 0.5f
    val accent = if (dark) lerp(c, Color.White, 0.35f) else c
    val amount = when (tint) {
        0 -> 0f
        1 -> if (dark) 0.10f else 0.07f
        else -> if (dark) 0.20f else 0.16f
    }
    fun wash(x: Color, k: Float = 1f) = lerp(x, c, (amount * k).coerceAtMost(0.5f))
    return base.copy(
        primary = accent,
        onPrimary = Color(Appearance.onColorFor(accent.value.toLong().let {
            // Color.value packs into ULong; rebuild ARGB for the contrast pick.
            ((accent.alpha * 255).toInt().toLong() shl 24) or
                ((accent.red * 255).toInt().toLong() shl 16) or
                ((accent.green * 255).toInt().toLong() shl 8) or
                (accent.blue * 255).toInt().toLong()
        }.toInt())),
        primaryContainer = lerp(base.surface, c, if (dark) 0.35f else 0.22f),
        onPrimaryContainer = base.onSurface,
        secondaryContainer = lerp(base.surface, c, if (dark) 0.32f else 0.20f),
        onSecondaryContainer = base.onSurface,
        background = wash(base.background),
        surface = wash(base.surface),
        surfaceVariant = wash(base.surfaceVariant, 1.3f),
        surfaceContainerLowest = wash(base.surfaceContainerLowest),
        surfaceContainerLow = wash(base.surfaceContainerLow, 1.3f),
        surfaceContainer = wash(base.surfaceContainer, 1.4f),
        surfaceContainerHigh = wash(base.surfaceContainerHigh, 1.5f),
        surfaceContainerHighest = wash(base.surfaceContainerHighest, 1.6f)
    )
}

private fun schemeFor(a: AppearanceState, systemDark: Boolean): ColorScheme {
    var scheme = if (Appearance.isDark(a.mode, systemDark)) DarkColors else LightColors
    if (a.mode == Appearance.MODE_BLACK) scheme = scheme.copy(
        background = Color.Black, surface = Color.Black,
        surfaceContainerLowest = Color.Black,
        surfaceContainerLow = Color(0xFF0A0A0A), surfaceContainer = Color(0xFF121212),
        surfaceContainerHigh = Color(0xFF1A1A1A),
        surfaceContainerHighest = Color(0xFF222222), surfaceVariant = Color(0xFF1A1A1A)
    )
    if (a.skin != 0L) scheme = skinned(scheme, Color(a.skin), a.tint)
    return scheme
}

private fun fontFamilyFor(id: String): FontFamily? = when (id) {
    "serif" -> FontFamily.Serif
    "mono" -> FontFamily.Monospace
    "handwritten" -> FontFamily.Cursive
    "system" -> FontFamily.Default
    "condensed" -> FontFamily(
        androidx.compose.ui.text.font.Typeface(
            android.graphics.Typeface.create("sans-serif-condensed", android.graphics.Typeface.NORMAL)
        )
    )
    else -> null // "aalayam": keep the designed mixed typography
}

private fun typographyFor(font: String): Typography {
    val family = fontFamilyFor(font) ?: return AalayamTypography
    val b = AalayamTypography
    fun TextStyle.f() = copy(fontFamily = family)
    return b.copy(
        displayLarge = b.displayLarge.f(), displayMedium = b.displayMedium.f(),
        displaySmall = b.displaySmall.f(), headlineLarge = b.headlineLarge.f(),
        headlineMedium = b.headlineMedium.f(), headlineSmall = b.headlineSmall.f(),
        titleLarge = b.titleLarge.f(), titleMedium = b.titleMedium.f(),
        titleSmall = b.titleSmall.f(), bodyLarge = b.bodyLarge.f(),
        bodyMedium = b.bodyMedium.f(), bodySmall = b.bodySmall.f(),
        labelLarge = b.labelLarge.f(), labelMedium = b.labelMedium.f(),
        labelSmall = b.labelSmall.f()
    )
}

private val AalayamTypography = Typography(
    displayLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 40.sp, lineHeight = 44.sp, letterSpacing = (-0.5).sp),
    displayMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 38.sp, letterSpacing = (-0.4).sp),
    headlineLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 30.sp, lineHeight = 35.sp, letterSpacing = (-0.3).sp),
    headlineMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 30.sp),
    headlineSmall = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.SemiBold, fontSize = 21.sp, lineHeight = 26.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 19.sp, lineHeight = 24.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 21.sp, letterSpacing = 0.1.sp),
    titleSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp, letterSpacing = 0.2.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontSize = 12.5.sp, lineHeight = 17.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 13.sp, lineHeight = 17.sp, letterSpacing = 0.4.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp, lineHeight = 15.sp, letterSpacing = 0.6.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 10.5.sp, lineHeight = 14.sp, letterSpacing = 0.7.sp)
)

private val AvatarPalette = listOf(
    Color(0xFF8C2B34), Color(0xFFC75B1B), Color(0xFF9A7422), Color(0xFF2F6B4F),
    Color(0xFF3E5C8A), Color(0xFF6E3E7E), Color(0xFFA03C19), Color(0xFF5C6B2F)
)

private val GroupIcons: Map<String, String> = mapOf(
    SearchLogic.ALL to "🛕", SearchLogic.ARUPADAI to "🦚", SearchLogic.DIVYA to "🪷",
    SearchLogic.NAVAGRAHA to "🪐", SearchLogic.PANCHA_BHOOTA to "🌍",
    SearchLogic.JYOTIRLINGA to "🔱", SearchLogic.SHAKTI to "🌺",
    SearchLogic.SAPTA_PURI to "🏙️", SearchLogic.CHAR_DHAM to "🏔️",
    SearchLogic.PANCHARAMA to "🕉️", SearchLogic.ASHTA_VINAYAK to "🐘",
    SearchLogic.SAPTA_VIDANGA to "💃"
)

private val GroupGradients: List<List<Color>> = listOf(
    listOf(Color(0xFF5C141C), Color(0xFF9A3B2E)),
    listOf(Color(0xFF14524A), Color(0xFF2E8B74)),
    listOf(Color(0xFF6B2140), Color(0xFFB04A6E)),
    listOf(Color(0xFF2B2A5E), Color(0xFF5A4E9E)),
    listOf(Color(0xFF7A3B12), Color(0xFFC97B2D)),
    listOf(Color(0xFF33475B), Color(0xFF5B7E99)),
    listOf(Color(0xFF7A1F2B), Color(0xFFC2543A)),
    listOf(Color(0xFF3E4A1F), Color(0xFF71863A))
)

/** Immutable row model: cards receive stable values, no work in composition. */
@Immutable
private data class TempleUi(
    val temple: Temple,
    val key: String,
    val isFav: Boolean,
    val status: OpenNow.Status,
    val firstTag: String,
    val avatarColor: Color,
    val distanceKm: Double? = null
)

private fun Temple.toUi(
    favs: Set<String>, statusMap: Map<String, OpenNow.Status>, distanceKm: Double? = null
): TempleUi {
    val k = UserData.key(this)
    return TempleUi(
        temple = this, key = k, isFav = favs.contains(k),
        status = statusMap[k] ?: OpenNow.Status.UNKNOWN,
        firstTag = if (tags.isEmpty()) "" else tags.substringBefore("  -  "),
        avatarColor = AvatarPalette[Math.floorMod(name.hashCode(), AvatarPalette.size)],
        distanceKm = distanceKm
    )
}

/** Entry point called from MainActivity (Java) — keeps the launcher class stable. */
fun setAalayamContent(activity: ComponentActivity) {
    activity.setContent {
        val context = LocalContext.current
        val prefs = remember { context.getSharedPreferences("aalayam", Context.MODE_PRIVATE) }
        var appearance by remember { mutableStateOf(loadAppearance(prefs)) }
        val density = LocalDensity.current
        // Text size multiplies the phone's own font scale (accessibility-safe).
        val scaled = remember(density, appearance.fontScale) {
            Density(density.density, density.fontScale * appearance.fontScale)
        }
        CompositionLocalProvider(
            LocalDensity provides scaled,
            LocalHeroGradient provides heroGradientFor(appearance.skin)
        ) {
            MaterialTheme(
                colorScheme = schemeFor(appearance, isSystemInDarkTheme()),
                typography = typographyFor(appearance.font)
            ) {
                AalayamApp(appearance) { updated ->
                    appearance = updated
                    saveAppearance(prefs, updated)
                }
            }
        }
    }
}

// Short labels so all six tabs fit on narrow phones without wrapping
// (v2.4.1: "Favourites" wrapped to two lines). Screen titles keep the
// full names ("Favourites", "Near me").
private enum class Tab(val label: String, val icon: String) {
    HOME("Home", "⌂"), NEARBY("Near", "◎"), GROUPS("Groups", "❖"),
    FAVOURITES("Saved", "★"), RECENT("Recent", "◷"), SETTINGS("Settings", "⚙")
}

@Composable
private fun AalayamApp(appearance: AppearanceState, onAppearance: (AppearanceState) -> Unit) {
    val context = LocalContext.current
    val all = remember { TempleData.all() }
    val prefs = remember { context.getSharedPreferences("aalayam", Context.MODE_PRIVATE) }

    // Precompute once: open-now status for every temple, state list, group counts.
    val statusMap = remember(all) {
        val c = Calendar.getInstance()
        val mins = c.get(Calendar.HOUR_OF_DAY) * 60 + c.get(Calendar.MINUTE)
        val dow = ((c.get(Calendar.DAY_OF_WEEK) + 5) % 7) + 1 // Mon=1..Sun=7
        all.associate { UserData.key(it) to OpenNow.status(it.hours, mins, dow) }
    }
    val openCount = remember(statusMap) { statusMap.values.count { it == OpenNow.Status.OPEN } }
    val states = remember(all) { SearchLogic.states(all) }
    val collections = remember { SearchLogic.collections() }
    val groupCounts = remember(all, collections) {
        collections.associateWith { SearchLogic.filter(all, "", "All", it).size }
    }

    var tab by remember { mutableStateOf(Tab.HOME) }
    var detail by remember { mutableStateOf<Temple?>(null) }
    var query by remember { mutableStateOf("") }
    var selectedState by remember { mutableStateOf("All") }
    var collection by remember { mutableStateOf(SearchLogic.ALL) }
    var sortByState by remember { mutableStateOf(false) }
    var favs by remember {
        mutableStateOf<LinkedHashSet<String>>(UserData.decodeSet(prefs.getString("favourites", "")))
    }
    var recents by remember {
        mutableStateOf<List<String>>(UserData.decodeList(prefs.getString("recents", "")))
    }

    fun save() {
        prefs.edit()
            .putString("favourites", UserData.encode(favs))
            .putString("recents", UserData.encode(recents))
            .apply()
    }
    fun toggleFav(t: Temple) {
        val copy = LinkedHashSet(favs)
        val now = UserData.toggleFavourite(copy, t)
        favs = copy; save()
        Toast.makeText(
            context,
            if (now) "Added to favourites ★" else "Removed from favourites",
            Toast.LENGTH_SHORT
        ).show()
    }
    fun openDetail(t: Temple) {
        recents = UserData.addRecent(recents, t); save()
        detail = t
    }
    fun applyImport(newFavs: LinkedHashSet<String>, newRecents: List<String>) {
        favs = newFavs; recents = newRecents; save()
    }
    // Stable lambdas so list items don't recompose on unrelated state changes.
    val onToggleFav = remember { { t: Temple -> toggleFav(t) } }
    val onOpen = remember { { t: Temple -> openDetail(t) } }

    BackHandler(enabled = detail != null) { detail = null }
    BackHandler(enabled = detail == null && tab != Tab.HOME) { tab = Tab.HOME }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            BottomNav(selected = if (detail == null) tab else null) { tb ->
                tab = tb; detail = null
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            val current = detail
            if (current != null) {
                DetailScreen(
                    ui = remember(current, favs) { current.toUi(favs, statusMap) },
                    onBack = { detail = null },
                    onToggleFav = onToggleFav
                )
            } else when (tab) {
                Tab.HOME -> HomeScreen(
                    all = all, statusMap = statusMap, openCount = openCount,
                    states = states, groupCounts = groupCounts,
                    query = query, onQuery = { query = it },
                    selectedState = selectedState, onState = { selectedState = it },
                    collection = collection,
                    onCollection = { collection = it },
                    sortByState = sortByState, onToggleSort = { sortByState = !sortByState },
                    favs = favs, onToggleFav = onToggleFav, onOpen = onOpen,
                    onNearMe = { tab = Tab.NEARBY }
                )
                Tab.NEARBY -> NearbyScreen(
                    all = all, favs = favs, statusMap = statusMap,
                    onToggleFav = onToggleFav, onOpen = onOpen
                )
                Tab.GROUPS -> GroupsScreen(collections, groupCounts) { col ->
                    collection = col; selectedState = "All"; tab = Tab.HOME
                }
                Tab.FAVOURITES -> SimpleListScreen(
                    title = "Favourites", icon = "★",
                    subtitle = "Temples you starred, saved on this phone",
                    temples = remember(all, favs) {
                        UserData.sorted(UserData.resolve(all, favs), UserData.Sort.NAME)
                    },
                    emptyText = "No favourites yet — tap ☆ on any temple.",
                    favs = favs, statusMap = statusMap,
                    onToggleFav = onToggleFav, onOpen = onOpen
                )
                Tab.RECENT -> SimpleListScreen(
                    title = "Recently viewed", icon = "◷",
                    subtitle = "Last temples you opened",
                    temples = remember(all, recents) { UserData.resolve(all, recents) },
                    emptyText = "Nothing viewed yet — open a temple and it will appear here.",
                    favs = favs, statusMap = statusMap,
                    onToggleFav = onToggleFav, onOpen = onOpen
                )
                Tab.SETTINGS -> SettingsScreen(
                    all = all, favs = favs, recents = recents,
                    appearance = appearance, onAppearance = onAppearance,
                    onApplyImport = { f, r -> applyImport(f, r) }
                )
            }
        }
    }
}

// ---------- Bottom navigation (v2.4.1) ----------
// Six tabs are too many for stock NavigationBarItem label sizing on narrow
// phones ("Favourites" wrapped, labels sat unevenly). This keeps the
// Material 3 look — indicator pill behind the selected icon, label below —
// with equal-weight cells, short labels, and single-line text that can
// never wrap, whatever the screen width or font scale.
@Composable
private fun BottomNav(selected: Tab?, onSelect: (Tab) -> Unit) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shadowElevation = 8.dp
    ) {
        Row(
            Modifier.fillMaxWidth().navigationBarsPadding()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Tab.values().forEach { tb ->
                val isSelected = selected == tb
                val tint = if (isSelected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                Column(
                    Modifier.weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .selectable(selected = isSelected, role = Role.Tab) { onSelect(tb) }
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        Modifier.size(width = 44.dp, height = 28.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (isSelected)
                                    MaterialTheme.colorScheme.primaryContainer
                                else Color.Transparent
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(tb.icon, fontSize = 18.sp, color = tint, maxLines = 1)
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        tb.label,
                        fontSize = 11.sp,
                        lineHeight = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = tint,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

// ---------- Decorative temple touches (cheap Canvas, drawn once per hero) ----------
@Composable
private fun GopuramSilhouette(modifier: Modifier = Modifier, color: Color) {
    Canvas(modifier.semantics { contentDescription = "" }) {
        val w = size.width; val h = size.height
        // Stepped gopuram tower, right-aligned, with kalasam finial.
        val tiers = 6
        val tierH = h * 0.82f / tiers
        for (i in 0 until tiers) {
            val frac = 1f - i * 0.13f
            val tw = w * 0.72f * frac
            val x = w - tw
            val y = h - (i + 1) * tierH
            drawRect(color, topLeft = Offset(x, y), size = androidx.compose.ui.geometry.Size(tw, tierH * 0.92f))
        }
        val cx = w - w * 0.72f * (1f - (tiers - 1) * 0.13f) / 2f
        val topY = h - tiers * tierH
        val finial = Path().apply {
            moveTo(cx, topY - h * 0.16f)
            lineTo(cx - w * 0.035f, topY)
            lineTo(cx + w * 0.035f, topY)
            close()
        }
        drawPath(finial, color)
        drawCircle(color, radius = w * 0.018f, center = Offset(cx, topY - h * 0.17f))
        // Kolam dots along the base.
        var dx = w * 0.04f
        while (dx < w * 0.30f) {
            drawCircle(color, radius = 2.2f, center = Offset(dx, h * 0.94f))
            dx += w * 0.055f
        }
    }
}

@Composable
private fun HeroHeader(
    title: String, subtitle: String, modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit = {}
) {
    Surface(
        shape = RoundedCornerShape(30.dp),
        shadowElevation = 8.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            Modifier.background(
                Brush.linearGradient(
                    LocalHeroGradient.current
                )
            )
        ) {
            GopuramSilhouette(
                Modifier.align(Alignment.BottomEnd).width(150.dp).height(150.dp),
                color = Color.White.copy(alpha = 0.14f)
            )
            Column(Modifier.padding(horizontal = 24.dp, vertical = 24.dp)) {
                Text(title, style = MaterialTheme.typography.displayMedium, color = Color(0xFFFFF3E0))
                Spacer(Modifier.height(4.dp))
                Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = Color(0xFFF3D9BE))
                content()
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, trailing: String = "") {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.width(4.dp).height(20.dp).clip(RoundedCornerShape(2.dp))
                .background(MaterialTheme.colorScheme.secondary)
        )
        Spacer(Modifier.width(10.dp))
        Text(title, style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.weight(1f))
        if (trailing.isNotEmpty()) {
            Text(trailing, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

// ---------- Home ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    all: List<Temple>, statusMap: Map<String, OpenNow.Status>, openCount: Int,
    states: List<String>, groupCounts: Map<String, Int>,
    query: String, onQuery: (String) -> Unit,
    selectedState: String, onState: (String) -> Unit,
    collection: String, onCollection: (String) -> Unit,
    sortByState: Boolean, onToggleSort: () -> Unit,
    favs: Set<String>, onToggleFav: (Temple) -> Unit, onOpen: (Temple) -> Unit,
    onNearMe: () -> Unit
) {
    // Filtering runs only when its inputs change; typing state lives above but
    // remember() keys keep the 294-temple filter out of unrelated recompositions.
    val shown by remember(all, query, selectedState, collection, sortByState, favs, statusMap) {
        derivedStateOf {
            UserData.sorted(
                SearchLogic.filter(all, query, selectedState, collection),
                if (sortByState) UserData.Sort.STATE else UserData.Sort.NAME
            ).map { it.toUi(favs, statusMap) }
        }
    }
    val greeting = remember {
        when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
            in 4..11 -> "Vanakkam, good morning"
            in 12..16 -> "Vanakkam, good afternoon"
            else -> "Vanakkam, good evening"
        }
    }
    val featured = remember {
        listOf(SearchLogic.ARUPADAI, SearchLogic.DIVYA, SearchLogic.NAVAGRAHA, SearchLogic.JYOTIRLINGA)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "hero", contentType = "hero") {
            HeroHeader("Aalayam", "$greeting 🙏") {
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    HeroStat("${all.size}", "temples")
                    HeroStat("$openCount", "open now")
                    HeroStat("${groupCounts.size - 1}", "collections")
                }
                Spacer(Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.18f),
                    modifier = Modifier.fillMaxWidth().clickable { onNearMe() }
                ) {
                    Row(
                        Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("📍", fontSize = 18.sp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Temples near me",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White)
                            Text("Nearest temples from your current location",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFF3D9BE))
                        }
                        Text("→", color = Color.White, fontSize = 18.sp,
                            fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        item(key = "search", contentType = "search") {
            SearchBar(
                query = query,
                onQueryChange = onQuery,
                onSearch = {},
                active = false,
                onActiveChange = {},
                placeholder = { Text("Search temple, city, deity, group…") },
                leadingIcon = { Text("⌕", fontSize = 20.sp) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQuery("") }) { Text("✕") }
                    }
                },
                colors = SearchBarDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ),
                modifier = Modifier.fillMaxWidth()
            ) {}
        }
        item(key = "featured", contentType = "featured") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader("Sacred collections")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(featured, key = { it }, contentType = { "featured-card" }) { col ->
                        val idx = Math.floorMod(col.hashCode(), GroupGradients.size)
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            shadowElevation = 4.dp,
                            modifier = Modifier.width(168.dp).clickable { onCollection(col) }
                        ) {
                            Column(
                                Modifier
                                    .background(Brush.linearGradient(GroupGradients[idx]))
                                    .padding(16.dp)
                            ) {
                                Text(GroupIcons[col] ?: "🛕", fontSize = 26.sp)
                                Spacer(Modifier.height(8.dp))
                                Text(col, style = MaterialTheme.typography.titleSmall,
                                    color = Color.White, maxLines = 2,
                                    overflow = TextOverflow.Ellipsis)
                                Text("${groupCounts[col] ?: 0} temples",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.82f))
                            }
                        }
                    }
                }
            }
        }
        if (collection != SearchLogic.ALL) {
            item(key = "collection-chip", contentType = "chip") {
                InputChip(
                    selected = true,
                    onClick = { onCollection(SearchLogic.ALL) },
                    label = { Text("❖ $collection") },
                    trailingIcon = { Text("✕") }
                )
            }
        }
        item(key = "states", contentType = "states") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(states, key = { it }, contentType = { "state-chip" }) { st ->
                    FilterChip(
                        selected = st == selectedState,
                        onClick = { onState(st) },
                        label = { Text(st) }
                    )
                }
            }
        }
        item(key = "count", contentType = "count") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        if (shown.isEmpty()) "No temples match"
                        else "${shown.size} temple${if (shown.size == 1) "" else "s"}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        if (shown.isEmpty()) "Try another search or state."
                        else "Tap a temple for darshan & pooja details",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                AssistChip(
                    onClick = onToggleSort,
                    label = { Text("⇅ ${if (sortByState) "State" else "Name A–Z"}") }
                )
            }
        }
        items(shown, key = { it.key }, contentType = { "temple" }) { ui ->
            TempleCard(ui, onToggleFav, onOpen)
        }
    }
}

@Composable
private fun HeroStat(value: String, label: String) {
    Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.16f)) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = Color.White)
            Text(label, style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFF3D9BE))
        }
    }
}

@Composable
private fun SimpleListScreen(
    title: String, icon: String, subtitle: String, temples: List<Temple>, emptyText: String,
    favs: Set<String>, statusMap: Map<String, OpenNow.Status>,
    onToggleFav: (Temple) -> Unit, onOpen: (Temple) -> Unit
) {
    val rows = remember(temples, favs, statusMap) { temples.map { it.toUi(favs, statusMap) } }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "header", contentType = "header") {
            Column {
                Text("$icon  $title", style = MaterialTheme.typography.headlineLarge)
                Spacer(Modifier.height(4.dp))
                Text(subtitle, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(6.dp))
                Text(
                    if (rows.isEmpty()) emptyText
                    else "${rows.size} temple${if (rows.size == 1) "" else "s"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        items(rows, key = { it.key }, contentType = { "temple" }) { ui ->
            TempleCard(ui, onToggleFav, onOpen)
        }
    }
}

// ---------- Near me (v2.4): location permission only when tapped ----------
// Location is read on the phone to sort temples by approximate distance.
// It is never stored, never shared, and the rest of the app works fully
// without the permission.
private fun hasLocationPermission(context: Context): Boolean =
    context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED ||
    context.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED

@Composable
private fun NearbyScreen(
    all: List<Temple>, favs: Set<String>, statusMap: Map<String, OpenNow.Status>,
    onToggleFav: (Temple) -> Unit, onOpen: (Temple) -> Unit
) {
    val context = LocalContext.current
    var granted by remember { mutableStateOf(hasLocationPermission(context)) }
    var deniedOnce by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    var location by remember { mutableStateOf<Location?>(null) }
    var cityName by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var locationOff by remember { mutableStateOf(false) }
    var radius by remember { mutableStateOf(50) }
    var refreshTick by remember { mutableStateOf(0) }
    val listenerRef = remember { mutableStateOf<LocationListener?>(null) }

    fun stopUpdates() {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        listenerRef.value?.let { lm?.removeUpdates(it) }
        listenerRef.value = null
    }
    DisposableEffect(Unit) { onDispose { stopUpdates() } }

    fun fetchLocation() {
        if (!hasLocationPermission(context)) { granted = false; return }
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        if (lm == null) { error = "Location is not available on this phone."; return }
        val providers = listOf(
            LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        ).filter { try { lm.isProviderEnabled(it) } catch (e: Exception) { false } }
        if (providers.isEmpty()) {
            locationOff = true; loading = false
            error = "Location (GPS) is turned off on this phone."
            return
        }
        locationOff = false; error = null
        // Instant answer from the last known fix, then a fresh update.
        var best: Location? = null
        for (p in providers) {
            try {
                val l = lm.getLastKnownLocation(p)
                if (l != null && (best == null || l.time > best.time)) best = l
            } catch (e: SecurityException) { granted = false; return }
        }
        if (best != null) location = best
        loading = best == null
        stopUpdates()
        val listener = object : LocationListener {
            override fun onLocationChanged(l: Location) {
                location = l; loading = false; error = null; stopUpdates()
            }
            @Deprecated("Deprecated in Java")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
            override fun onProviderEnabled(provider: String) {}
            override fun onProviderDisabled(provider: String) {}
        }
        listenerRef.value = listener
        try {
            for (p in providers) {
                if (p != LocationManager.PASSIVE_PROVIDER) {
                    lm.requestLocationUpdates(p, 0L, 0f, listener, Looper.getMainLooper())
                }
            }
        } catch (e: SecurityException) { granted = false; loading = false; return }
        // Don't spin forever indoors: after 20s keep the last known fix
        // if we have one, else explain.
        Handler(Looper.getMainLooper()).postDelayed({
            if (listenerRef.value === listener) {
                stopUpdates(); loading = false
                if (location == null) {
                    error = "Couldn't get your location yet. Try again outdoors " +
                        "or near a window — GPS can be slow inside buildings."
                }
            }
        }, 20_000)
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        if (result.values.any { it }) {
            granted = true; deniedOnce = false; refreshTick++
        } else {
            granted = false; deniedOnce = true
        }
    }

    // Fetch only after permission is granted (never on app launch), and
    // again when the user taps Refresh.
    LaunchedEffect(granted, refreshTick) { if (granted) fetchLocation() }

    // City name: offline nearest-temple-town fallback first, then Android's
    // Geocoder refines it when it has an answer (it may need network).
    LaunchedEffect(location) {
        val loc = location ?: return@LaunchedEffect
        cityName = Nearby.nearestCityName(loc.latitude, loc.longitude)
        try {
            val geocoder = Geocoder(context, Locale.getDefault())
            if (Build.VERSION.SDK_INT >= 33) {
                geocoder.getFromLocation(loc.latitude, loc.longitude, 1) { addresses ->
                    val name = addresses.firstOrNull()?.let {
                        it.locality ?: it.subAdminArea ?: it.adminArea
                    }
                    if (!name.isNullOrBlank()) cityName = name
                }
            } else {
                Thread {
                    try {
                        @Suppress("DEPRECATION")
                        val addresses = geocoder.getFromLocation(
                            loc.latitude, loc.longitude, 1)
                        val name = addresses?.firstOrNull()?.let {
                            it.locality ?: it.subAdminArea ?: it.adminArea
                        }
                        if (!name.isNullOrBlank()) cityName = name
                    } catch (e: Exception) { /* keep offline fallback */ }
                }.start()
            }
        } catch (e: Exception) { /* keep offline fallback */ }
    }

    val rows = remember(all, location, radius, favs, statusMap) {
        val loc = location ?: return@remember emptyList<TempleUi>()
        Nearby.sortedByDistance(all, loc.latitude, loc.longitude, radius)
            .map { it.temple.toUi(favs, statusMap, it.km) }
    }
    val nearestOverall = remember(all, location) {
        val loc = location ?: return@remember null
        Nearby.sortedByDistance(all, loc.latitude, loc.longitude, 0).firstOrNull()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "header", contentType = "header") {
            Column {
                Text("📍  Near me", style = MaterialTheme.typography.headlineLarge)
                Spacer(Modifier.height(4.dp))
                Text(
                    if (location != null && cityName.isNotEmpty())
                        "Temples near $cityName, nearest first"
                    else "Temples near your current location, nearest first",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (!granted) {
            item(key = "permission", contentType = "card") {
                DetailCard("📍", "See temples near you") {
                    BodyText(
                        "Allow location and Aalayam will show the nearest " +
                            "temples from where you are — handy in a new city."
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Your location is used only on this phone to sort " +
                            "temples by distance. It is never stored and never " +
                            "shared. Everything else in the app works without it.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = {
                            permissionLauncher.launch(arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            ))
                        },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text("📍"); Spacer(Modifier.width(8.dp)); Text("Allow location")
                    }
                    if (deniedOnce) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "No problem — the app works fully without location. " +
                                "If you change your mind, allow it in app settings:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = {
                                try {
                                    context.startActivity(Intent(
                                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                        Uri.parse("package:" + context.packageName)))
                                } catch (e: Exception) {
                                    Toast.makeText(context,
                                        "Open Settings → Apps → Aalayam → Permissions",
                                        Toast.LENGTH_LONG).show()
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(54.dp),
                            shape = RoundedCornerShape(18.dp)
                        ) { Text("Open app settings") }
                    }
                }
            }
        } else {
            item(key = "status", contentType = "card") {
                DetailCard("◎", if (cityName.isNotEmpty()) "Near $cityName" else "Your location") {
                    when {
                        loading -> Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 3.dp)
                            Spacer(Modifier.width(12.dp))
                            Text("Finding your location…",
                                style = MaterialTheme.typography.bodyLarge)
                        }
                        location != null -> {
                            val loc = location!!
                            Text(
                                "Showing temples nearest to you" +
                                    if (loc.hasAccuracy())
                                        "  •  location accuracy ~${loc.accuracy.toInt()} m"
                                    else "",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        error != null -> Text(error!!,
                            style = MaterialTheme.typography.bodyLarge)
                        else -> Text("Tap Refresh to find your location.",
                            style = MaterialTheme.typography.bodyLarge)
                    }
                    if (error != null && location != null) {
                        Spacer(Modifier.height(6.dp))
                        Text(error!!, style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { refreshTick++ },
                            modifier = Modifier.weight(1f).height(50.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("↻"); Spacer(Modifier.width(6.dp)); Text("Refresh location")
                        }
                        if (locationOff) {
                            OutlinedButton(
                                onClick = {
                                    try {
                                        context.startActivity(
                                            Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                                    } catch (e: Exception) {
                                        Toast.makeText(context,
                                            "Open Settings → Location and turn it on",
                                            Toast.LENGTH_LONG).show()
                                    }
                                },
                                modifier = Modifier.weight(1f).height(50.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) { Text("Turn on GPS") }
                        }
                    }
                }
            }

            if (location != null) {
                item(key = "radius", contentType = "chips") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(Nearby.RADII_KM.toList(), key = { it },
                                contentType = { "radius-chip" }) { r ->
                                FilterChip(
                                    selected = radius == r,
                                    onClick = { radius = r },
                                    label = { Text(if (r == 0) "All, sorted" else "Within $r km") }
                                )
                            }
                        }
                        Text(
                            when {
                                rows.isNotEmpty() ->
                                    "${rows.size} temple${if (rows.size == 1) "" else "s"}" +
                                        if (radius > 0) " within $radius km" else ", nearest first"
                                radius > 0 && nearestOverall != null ->
                                    "No temples within $radius km. Nearest is " +
                                        "${nearestOverall.temple.name} " +
                                        "(${Nearby.formatDistance(nearestOverall.km)}) — " +
                                        "try a bigger radius."
                                else -> "No temples found."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                items(rows, key = { it.key }, contentType = { "temple" }) { ui ->
                    TempleCard(ui, onToggleFav, onOpen)
                }
                item(key = "note", contentType = "note") {
                    Text(
                        "Distances are approximate (temple town/city centre, " +
                            "straight line) — use the Maps button on a temple " +
                            "for exact directions. Your location is never " +
                            "stored or shared.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// ---------- Groups ----------
@Composable
private fun GroupsScreen(
    collections: List<String>, groupCounts: Map<String, Int>, onPick: (String) -> Unit
) {
    val groups = remember(collections) { collections.filter { it != SearchLogic.ALL } }
    Column(Modifier.fillMaxSize()) {
        Column(Modifier.padding(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 6.dp)) {
            Text("Temple groups", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(4.dp))
            Text("Sacred collections — tap one to explore",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            gridItems(groups, key = { it }, contentType = { "group" }) { col ->
                val idx = Math.floorMod(col.hashCode(), GroupGradients.size)
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    shadowElevation = 5.dp,
                    modifier = Modifier.fillMaxWidth().height(148.dp).clickable { onPick(col) }
                ) {
                    Box(Modifier.background(Brush.linearGradient(GroupGradients[idx]))) {
                        GopuramSilhouette(
                            Modifier.align(Alignment.BottomEnd).width(84.dp).height(84.dp),
                            color = Color.White.copy(alpha = 0.16f)
                        )
                        Column(Modifier.padding(16.dp)) {
                            Text(GroupIcons[col] ?: "🛕", fontSize = 30.sp)
                            Spacer(Modifier.weight(1f))
                            Text(col, style = MaterialTheme.typography.titleMedium,
                                color = Color.White, maxLines = 2,
                                overflow = TextOverflow.Ellipsis)
                            Text("${groupCounts[col] ?: 0} temples",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f))
                        }
                    }
                }
            }
        }
    }
}

// ---------- Temple card ----------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TempleCard(ui: TempleUi, onToggleFav: (Temple) -> Unit, onOpen: (Temple) -> Unit) {
    val t = ui.temple
    Card(
        onClick = { onOpen(t) },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(24.dp))
    ) {
        Row(Modifier.padding(start = 18.dp, top = 18.dp, bottom = 18.dp, end = 8.dp)) {
            // Monogram medallion: cheap, image-free, stable colour per temple.
            Box(
                Modifier.size(56.dp).clip(CircleShape)
                    .background(Brush.linearGradient(listOf(ui.avatarColor, ui.avatarColor.copy(alpha = 0.72f)))),
                contentAlignment = Alignment.Center
            ) {
                Text(t.name.take(1), color = Color.White,
                    style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(t.name, style = MaterialTheme.typography.titleMedium,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(2.dp))
                // Wrap (don't truncate) so long city/state names stay readable.
                Text("${t.city}  •  ${t.state}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(t.deity, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(10.dp))
                // FlowRow: pills wrap to the next line instead of squeezing
                // the distance pill off the card edge (v2.4 screenshot).
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    StatusPill(ui.status)
                    if (ui.distanceKm != null) {
                        Surface(shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer) {
                            Text("📍 ${Nearby.formatDistance(ui.distanceKm)}",
                                Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1, softWrap = false)
                        }
                    }
                    if (ui.firstTag.isNotEmpty()) {
                        Surface(shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.tertiaryContainer) {
                            Text(ui.firstTag,
                                Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                maxLines = 1, softWrap = false)
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("◷  ${t.hours}", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            IconButton(onClick = { onToggleFav(t) }) {
                Text(if (ui.isFav) "★" else "☆", fontSize = 24.sp,
                    color = if (ui.isFav) Gold else MaterialTheme.colorScheme.outline)
            }
        }
    }
}

@Composable
private fun StatusPill(status: OpenNow.Status) {
    val (bg, fg, dot) = when (status) {
        OpenNow.Status.OPEN -> Triple(Color(0xFFDFF2E4), Color(0xFF14532D), Color(0xFF2E8B57))
        OpenNow.Status.CLOSED -> Triple(Color(0xFFF9E2DE), Color(0xFF6E1710), Color(0xFFB23C32))
        else -> Triple(Color(0xFFEDE6DA), Color(0xFF5A4A36), Color(0xFF8C8278))
    }
    val dark = isSystemInDarkTheme()
    Surface(shape = RoundedCornerShape(50), color = if (dark) bg.copy(alpha = 0.22f) else bg) {
        Row(
            Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(7.dp).clip(CircleShape).background(dot))
            Spacer(Modifier.width(6.dp))
            Text(OpenNow.label(status),
                style = MaterialTheme.typography.labelSmall,
                color = if (dark) Color(0xFFF3E7DA) else fg,
                fontWeight = FontWeight.SemiBold, maxLines = 1, softWrap = false)
        }
    }
}

// ---------- Detail ----------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DetailScreen(ui: TempleUi, onBack: () -> Unit, onToggleFav: (Temple) -> Unit) {
    val t = ui.temple
    val context = LocalContext.current
    Column(Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "back", contentType = "back") {
                TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 4.dp)) {
                    Text("←", fontSize = 18.sp)
                    Spacer(Modifier.width(6.dp)); Text("Back")
                }
            }
            item(key = "hero", contentType = "hero") {
                Surface(shape = RoundedCornerShape(30.dp), shadowElevation = 8.dp,
                    modifier = Modifier.fillMaxWidth()) {
                    Box(
                        Modifier.background(
                            Brush.linearGradient(
                                LocalHeroGradient.current
                            )
                        )
                    ) {
                        GopuramSilhouette(
                            Modifier.align(Alignment.BottomEnd).width(170.dp).height(170.dp),
                            color = Color.White.copy(alpha = 0.15f)
                        )
                        Column(Modifier.padding(24.dp)) {
                            Box(
                                Modifier.size(68.dp).clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.18f))
                                    .border(1.dp, Color.White.copy(alpha = 0.45f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(t.name.take(1), color = Color(0xFFFFF3E0),
                                    style = MaterialTheme.typography.displaySmall,
                                    fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(16.dp))
                            Text(t.name, style = MaterialTheme.typography.headlineLarge,
                                color = Color(0xFFFFF3E0))
                            Spacer(Modifier.height(4.dp))
                            Text("${t.city}  •  ${t.state}",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFFF3D9BE))
                            Spacer(Modifier.height(14.dp))
                            StatusPill(ui.status)
                        }
                    }
                }
            }
            if (t.tags.isNotEmpty()) {
                item(key = "groups", contentType = "card") {
                    DetailCard("❖", "Groups / collections") {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            t.tags.split("  -  ").forEach { tag ->
                                Surface(shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.tertiaryContainer) {
                                    Text(tag, Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer)
                                }
                            }
                        }
                    }
                }
            }
            item(key = "deity", contentType = "card") {
                DetailCard("🪷", "Deity") { BodyText(t.deity) }
            }
            item(key = "hours", contentType = "card") {
                DetailCard("◷", "Opening / darshan hours (approx)") { BodyText(t.hours) }
            }
            item(key = "poojas", contentType = "card") {
                DetailCard("🪔", "Main poojas / aartis") { BodyText(t.poojas) }
            }
            item(key = "note", contentType = "card") {
                DetailCard("ℹ", "Good to know") { BodyText(t.note) }
            }
            item(key = "warn", contentType = "warn") {
                Surface(shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()) {
                    Text("⚠️  Timings are approximate and change on festivals — verify before visiting.",
                        Modifier.padding(16.dp), style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer)
                }
            }
        }

        // Sticky action bar: Maps / Share / Save always within thumb reach.
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            shadowElevation = 10.dp
        ) {
            Row(
                Modifier.fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (!t.isCelestial) {
                    Button(
                        onClick = {
                            try {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(t.mapsUrl())))
                            } catch (e: Exception) {
                                Toast.makeText(context, "No maps app found", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.weight(1.2f).height(54.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text("📍"); Spacer(Modifier.width(6.dp)); Text("Maps")
                    }
                }
                OutlinedButton(
                    onClick = {
                        val i = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, t.name)
                            putExtra(Intent.EXTRA_TEXT, UserData.shareText(t))
                        }
                        context.startActivity(Intent.createChooser(i, "Share temple"))
                    },
                    modifier = Modifier.weight(1f).height(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text("↗"); Spacer(Modifier.width(6.dp)); Text("Share")
                }
                OutlinedButton(
                    onClick = { onToggleFav(t) },
                    modifier = Modifier.weight(1f).height(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text(if (ui.isFav) "★" else "☆",
                        color = if (ui.isFav) Gold else LocalContentColor.current)
                    Spacer(Modifier.width(6.dp)); Text(if (ui.isFav) "Saved" else "Save")
                }
            }
        }
    }
}

// ---------- Settings: about + favourites backup (v2.2) ----------
@Composable
private fun SettingsScreen(
    all: List<Temple>, favs: LinkedHashSet<String>, recents: List<String>,
    appearance: AppearanceState, onAppearance: (AppearanceState) -> Unit,
    onApplyImport: (LinkedHashSet<String>, List<String>) -> Unit
) {
    val context = LocalContext.current
    val versionName = remember {
        try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "?"
        } catch (e: Exception) { "?" }
    }
    var pendingBackup by remember { mutableStateOf<UserData.Backup?>(null) }

    fun backupJson(): String {
        val iso = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US).format(Date())
        return UserData.exportJson(favs, recents, versionName, iso)
    }
    fun toast(msg: String) = Toast.makeText(context, msg, Toast.LENGTH_LONG).show()

    // Export: user picks where the file goes (Storage Access Framework,
    // no permission needed). Suggested name carries the date.
    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use {
                    it.write(backupJson().toByteArray(Charsets.UTF_8))
                } ?: throw IllegalStateException("Could not open file")
                toast("Backup saved: ${favs.size} favourites, ${recents.size} recent ✓")
            } catch (e: Exception) {
                toast("Could not save backup: ${e.message}")
            }
        }
    }
    // Import: pick the backup file, parse it, then ask Merge or Replace.
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                val text = context.contentResolver.openInputStream(uri)?.use {
                    it.readBytes().toString(Charsets.UTF_8)
                } ?: throw IllegalStateException("Could not open file")
                pendingBackup = UserData.parseBackup(text)
            } catch (e: IllegalArgumentException) {
                toast("That file is not an Aalayam backup 🙏")
            } catch (e: Exception) {
                toast("Could not read that file: ${e.message}")
            }
        }
    }
    fun shareBackup() {
        try {
            val dir = File(context.cacheDir, "backups").apply { mkdirs() }
            val date = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
            val file = File(dir, "aalayam-favourites-$date.json")
            file.writeText(backupJson(), Charsets.UTF_8)
            val uri = FileProvider.getUriForFile(
                context, context.packageName + ".fileprovider", file)
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "application/json"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "Aalayam favourites backup")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Share Aalayam backup"))
        } catch (e: Exception) {
            toast("Could not share backup: ${e.message}")
        }
    }
    fun doImport(backup: UserData.Backup, replace: Boolean) {
        val result = UserData.applyImport(all, backup, favs, recents, replace)
        onApplyImport(result.favourites, result.recents)
        pendingBackup = null
        val skipped = result.favSkipped + result.recentSkipped
        toast(
            "Import done: ${result.favAdded} new favourites added" +
                (if (result.favAlready > 0) ", ${result.favAlready} already there" else "") +
                (if (skipped > 0) ", $skipped not in this app version (skipped)" else "") +
                " ✓"
        )
    }

    pendingBackup?.let { backup ->
        AlertDialog(
            onDismissRequest = { pendingBackup = null },
            title = { Text("Import backup?") },
            text = {
                Text(
                    "This file has ${backup.favourites.size} favourites and " +
                        "${backup.recents.size} recently viewed" +
                        (if (backup.exportedAt.isNotEmpty())
                            "\nExported: ${backup.exportedAt.take(10)}" else "") +
                        (if (backup.appVersion.isNotEmpty())
                            " (Aalayam ${backup.appVersion})" else "") +
                        "\n\nMerge keeps your current favourites and adds these. " +
                        "Replace removes your current favourites first."
                )
            },
            confirmButton = {
                TextButton(onClick = { doImport(backup, replace = false) }) { Text("Merge") }
            },
            dismissButton = {
                Row {
                    TextButton(onClick = { doImport(backup, replace = true) }) { Text("Replace") }
                    TextButton(onClick = { pendingBackup = null }) { Text("Cancel") }
                }
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "hero", contentType = "hero") {
            HeroHeader("Settings", "Aalayam  •  Version $versionName")
        }
        item(key = "appearance", contentType = "card") {
            AppearanceCard(appearance, onAppearance)
        }
        item(key = "about", contentType = "card") {
            DetailCard("🛕", "About Aalayam") {
                BodyText("Version $versionName")
                Spacer(Modifier.height(6.dp))
                Text(
                    "${all.size} temples  •  ${favs.size} favourites  •  " +
                        "${recents.size} recently viewed",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Darshan and pooja timings are approximate and change on " +
                        "festivals — verify before visiting. The app works fully " +
                        "offline. The only permission it asks for is location, " +
                        "only when you open Near me, to sort temples by " +
                        "distance on this phone — your location is never " +
                        "stored and never shared.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item(key = "backup", contentType = "card") {
            DetailCard("⭐", "Favourites backup") {
                Text(
                    "Save your favourites (and recently viewed) to a small file, " +
                        "then import it on a new phone. Nothing leaves your phone " +
                        "unless you share the file yourself.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {
                        val date = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                        exportLauncher.launch("aalayam-favourites-$date.json")
                    },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("⬇"); Spacer(Modifier.width(8.dp)); Text("Export favourites to file")
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = { shareBackup() },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text("↗"); Spacer(Modifier.width(8.dp)); Text("Share backup (WhatsApp, Drive…)")
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = { importLauncher.launch(arrayOf("*/*")) },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text("⬆"); Spacer(Modifier.width(8.dp)); Text("Import favourites from file")
                }
            }
        }
        item(key = "transfer", contentType = "card") {
            DetailCard("📱", "Moving to a new phone?") {
                BodyText(
                    "1. On the old phone: Settings → Export favourites to file " +
                        "(or Share backup to yourself).\n" +
                        "2. Install Aalayam on the new phone and copy the file over.\n" +
                        "3. On the new phone: Settings → Import favourites from " +
                        "file → choose Merge.\n\n" +
                        "Your starred temples will be back exactly as they were."
                )
            }
        }
    }
}


// ---------- Settings: appearance — skins, tint, mode, font (v2.3) ----------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AppearanceCard(a: AppearanceState, onChange: (AppearanceState) -> Unit) {
    DetailCard("🎨", "Appearance") {
        Text("Theme", style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(
                Appearance.MODE_SYSTEM to "Follow phone",
                Appearance.MODE_LIGHT to "Light",
                Appearance.MODE_DARK to "Dark",
                Appearance.MODE_BLACK to "Pure black"
            ).forEach { (id, label) ->
                FilterChip(a.mode == id, { onChange(a.copy(mode = id)) }, { Text(label) })
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("App colour", style = MaterialTheme.typography.titleSmall)
        Text(
            "One colour recolours the whole app — headers, buttons, chips and cards.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(10.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Appearance.SKIN_COLORS.indices.forEach { i ->
                val c = Appearance.SKIN_COLORS[i]
                val selected = a.skin == c
                Column(
                    Modifier.width(64.dp).padding(bottom = 8.dp)
                        .clickable { onChange(a.copy(skin = c)) },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        Modifier.size(44.dp).clip(CircleShape)
                            .background(Color(if (c == 0L) Appearance.DEFAULT_SWATCH else c))
                            .then(
                                if (selected) Modifier.border(
                                    3.dp, MaterialTheme.colorScheme.onSurface, CircleShape
                                ) else Modifier
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (selected) Text("✓", color = Color.White,
                            fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(Appearance.SKIN_NAMES[i],
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            // Custom colour (bonus beyond Sievr's presets): hue slider below.
            val customSelected = !Appearance.isPresetSkin(a.skin)
            Column(
                Modifier.width(64.dp).padding(bottom = 8.dp)
                    .clickable {
                        if (!customSelected) onChange(
                            a.copy(skin = Appearance.hueToArgb(280f))
                        )
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val customBg: Modifier = if (customSelected) {
                    Modifier.background(Color(a.skin))
                } else {
                    Modifier.background(
                        Brush.sweepGradient(
                            listOf(Color.Red, Color.Yellow, Color.Green,
                                Color.Cyan, Color.Blue, Color.Magenta, Color.Red)
                        )
                    )
                }
                Box(
                    Modifier.size(44.dp).clip(CircleShape).then(customBg)
                        .then(
                            if (customSelected) Modifier.border(
                                3.dp, MaterialTheme.colorScheme.onSurface, CircleShape
                            ) else Modifier
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (customSelected) Text("✓", color = Color.White,
                        fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
                Spacer(Modifier.height(4.dp))
                Text("Custom", style = MaterialTheme.typography.labelSmall, maxLines = 1)
            }
        }
        if (!Appearance.isPresetSkin(a.skin)) {
            Text("Custom colour", style = MaterialTheme.typography.labelMedium)
            Slider(
                value = Appearance.hueOf(a.skin),
                onValueChange = { onChange(a.copy(skin = Appearance.hueToArgb(it))) },
                valueRange = 0f..360f
            )
        }
        Spacer(Modifier.height(10.dp))
        Text("Background tint", style = MaterialTheme.typography.labelMedium)
        Spacer(Modifier.height(6.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(0 to "None", 1 to "Light", 2 to "Strong").forEach { (v, label) ->
                FilterChip(a.tint == v, { onChange(a.copy(tint = v)) }, { Text(label) })
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("Text size", style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Appearance.TEXT_SIZE_NAMES.indices.forEach { i ->
                val scale = Appearance.TEXT_SIZE_SCALES[i]
                FilterChip(
                    kotlin.math.abs(a.fontScale - scale) < 0.01f,
                    { onChange(a.copy(fontScale = scale)) },
                    { Text(Appearance.TEXT_SIZE_NAMES[i]) }
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("Font", style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Appearance.FONT_IDS.indices.forEach { i ->
                val id = Appearance.FONT_IDS[i]
                FilterChip(
                    a.font == id, { onChange(a.copy(font = id)) },
                    { Text(Appearance.FONT_NAMES[i], fontFamily = fontFamilyFor(id)) }
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        // Live preview: everything above applies instantly, this just shows it.
        Text("Preview", style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(8.dp))
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            modifier = Modifier.fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
        ) {
            Column {
                Box(
                    Modifier.fillMaxWidth()
                        .background(Brush.linearGradient(LocalHeroGradient.current))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text("Aalayam 🛕", style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFFFF3E0))
                }
                Column(Modifier.padding(16.dp)) {
                    Text("Kapaleeshwarar Temple, Mylapore",
                        style = MaterialTheme.typography.titleMedium)
                    Text("Morning 6:00–12:00  •  Evening 4:00–9:00",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(10.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer) {
                            Text("● Open now",
                                Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                        Spacer(Modifier.width(10.dp))
                        Button(onClick = {}, shape = RoundedCornerShape(14.dp)) {
                            Text("Maps")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailCard(icon: String, title: String, content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(24.dp))
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(34.dp).clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) { Text(icon, fontSize = 16.sp) }
                Spacer(Modifier.width(10.dp))
                Text(title.uppercase(), style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary)
            }
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun BodyText(s: String) {
    Text(s, style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface)
}
