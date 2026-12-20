package com.aravind.aalayam

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import java.util.Calendar
import java.util.LinkedHashSet

// ---------- Brand theme: deep maroon + saffron + gold on warm cream ----------
private val Maroon = Color(0xFF5C141C)
private val Saffron = Color(0xFFE87722)
private val Gold = Color(0xFFC9942C)
private val Cream = Color(0xFFFFF8EB)

private val LightColors = lightColorScheme(
    primary = Maroon, onPrimary = Color.White,
    secondary = Saffron, onSecondary = Color.White,
    tertiary = Gold,
    background = Cream, onBackground = Color(0xFF332018),
    surface = Color.White, onSurface = Color(0xFF332018),
    surfaceVariant = Color(0xFFFFE8CC), onSurfaceVariant = Color(0xFF6B4A35),
    outline = Color(0xFFD8BFA8)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB59A), onPrimary = Color(0xFF4A0E14),
    secondary = Color(0xFFFFB26B), onSecondary = Color(0xFF4A2400),
    tertiary = Color(0xFFE8C47A),
    background = Color(0xFF1A1114), onBackground = Color(0xFFF5E8DC),
    surface = Color(0xFF2A1E22), onSurface = Color(0xFFF5E8DC),
    surfaceVariant = Color(0xFF40302C), onSurfaceVariant = Color(0xFFD8BFA8),
    outline = Color(0xFF5A443C)
)

private val AvatarColors = listOf(
    Color(0xFFE87722), Color(0xFFA02832), Color(0xFFC9942C), Color(0xFF2E7D5A),
    Color(0xFF465AA0), Color(0xFF823C8C), Color(0xFFBE501E)
)

private fun statusNow(t: Temple): OpenNow.Status {
    val c = Calendar.getInstance()
    val mins = c.get(Calendar.HOUR_OF_DAY) * 60 + c.get(Calendar.MINUTE)
    val dow = ((c.get(Calendar.DAY_OF_WEEK) + 5) % 7) + 1 // Mon=1..Sun=7
    return OpenNow.status(t.hours, mins, dow)
}

private val GroupIcons: Map<String, String> = mapOf(
    SearchLogic.ALL to "🛕", SearchLogic.ARUPADAI to "🦚", SearchLogic.DIVYA to "🪷",
    SearchLogic.NAVAGRAHA to "🪐", SearchLogic.PANCHA_BHOOTA to "🌍",
    SearchLogic.JYOTIRLINGA to "🔱", SearchLogic.SHAKTI to "🌺",
    SearchLogic.SAPTA_PURI to "🏙️", SearchLogic.CHAR_DHAM to "🏔️",
    SearchLogic.PANCHARAMA to "🕉️", SearchLogic.ASHTA_VINAYAK to "🐘",
    SearchLogic.SAPTA_VIDANGA to "💃"
)

/** Entry point called from MainActivity (Java) — keeps the launcher class stable. */
fun setAalayamContent(activity: ComponentActivity) {
    activity.setContent {
        MaterialTheme(colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors) {
            AalayamApp()
        }
    }
}

private enum class Tab(val label: String) { HOME("Home"), GROUPS("Groups"), FAVOURITES("Favourites"), RECENT("Recent") }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AalayamApp() {
    val context = LocalContext.current
    val all = remember { TempleData.all() }
    val prefs = remember { context.getSharedPreferences("aalayam", Context.MODE_PRIVATE) }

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
            if (now) "Added to favourites ⭐" else "Removed from favourites",
            Toast.LENGTH_SHORT
        ).show()
    }
    fun openDetail(t: Temple) {
        recents = UserData.addRecent(recents, t); save()
        detail = t
    }

    BackHandler(enabled = detail != null) { detail = null }
    BackHandler(enabled = detail == null && tab != Tab.HOME) { tab = Tab.HOME }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = tab == Tab.HOME && detail == null,
                    onClick = { tab = Tab.HOME; detail = null },
                    icon = { Text("🏠") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = tab == Tab.GROUPS && detail == null,
                    onClick = { tab = Tab.GROUPS; detail = null },
                    icon = { Text("🏷️") },
                    label = { Text("Groups") }
                )
                NavigationBarItem(
                    selected = tab == Tab.FAVOURITES && detail == null,
                    onClick = { tab = Tab.FAVOURITES; detail = null },
                    icon = { Text("⭐") },
                    label = { Text("Favourites") }
                )
                NavigationBarItem(
                    selected = tab == Tab.RECENT && detail == null,
                    onClick = { tab = Tab.RECENT; detail = null },
                    icon = { Text("🕘") },
                    label = { Text("Recent") }
                )
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            val current = detail
            if (current != null) {
                DetailScreen(
                    t = current,
                    isFav = favs.contains(UserData.key(current)),
                    onBack = { detail = null },
                    onToggleFav = { toggleFav(current) }
                )
            } else when (tab) {
                Tab.HOME -> HomeScreen(
                    all = all, query = query, onQuery = { query = it },
                    selectedState = selectedState, onState = { selectedState = it },
                    collection = collection, onClearCollection = { collection = SearchLogic.ALL },
                    sortByState = sortByState, onToggleSort = { sortByState = !sortByState },
                    favs = favs, onToggleFav = ::toggleFav, onOpen = ::openDetail
                )
                Tab.GROUPS -> GroupsScreen(all) { col ->
                    collection = col; selectedState = "All"; tab = Tab.HOME
                }
                Tab.FAVOURITES -> SimpleListScreen(
                    title = "⭐ Favourites",
                    subtitle = "Temples you starred, saved on this phone",
                    temples = UserData.sorted(UserData.resolve(all, favs), UserData.Sort.NAME),
                    emptyText = "No favourites yet — tap ☆ on any temple.",
                    favs = favs, onToggleFav = ::toggleFav, onOpen = ::openDetail
                )
                Tab.RECENT -> SimpleListScreen(
                    title = "🕘 Recently viewed",
                    subtitle = "Last temples you opened",
                    temples = UserData.resolve(all, recents),
                    emptyText = "Nothing viewed yet — open a temple and it will appear here.",
                    favs = favs, onToggleFav = ::toggleFav, onOpen = ::openDetail
                )
            }
        }
    }
}

// ---------- Home ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    all: List<Temple>, query: String, onQuery: (String) -> Unit,
    selectedState: String, onState: (String) -> Unit,
    collection: String, onClearCollection: () -> Unit,
    sortByState: Boolean, onToggleSort: () -> Unit,
    favs: Set<String>, onToggleFav: (Temple) -> Unit, onOpen: (Temple) -> Unit
) {
    val shown = remember(query, selectedState, collection, sortByState) {
        UserData.sorted(
            SearchLogic.filter(all, query, selectedState, collection),
            if (sortByState) UserData.Sort.STATE else UserData.Sort.NAME
        )
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(28.dp),
                shadowElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    Modifier
                        .background(Brush.linearGradient(listOf(Maroon, Color(0xFFA03C19), Saffron)))
                        .padding(22.dp)
                ) {
                    Text("🛕 Aalayam", style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Hindu temples of India — darshan & pooja timings",
                        style = MaterialTheme.typography.bodyLarge, color = Color(0xFFFFEBD2))
                    Spacer(Modifier.height(6.dp))
                    Text("${all.size} temples • 108 Divya Desams • Arupadai Veedu • Navagraha • Offline",
                        style = MaterialTheme.typography.bodySmall, color = Color(0xFFFFDCB4))
                }
            }
        }
        item {
            SearchBar(
                query = query,
                onQueryChange = onQuery,
                onSearch = {},
                active = false,
                onActiveChange = {},
                placeholder = { Text("Search temple, city, deity, group…") },
                leadingIcon = { Text("🔍") },
                trailingIcon = {
                    AnimatedVisibility(query.isNotEmpty(), enter = fadeIn(), exit = fadeOut()) {
                        IconButton(onClick = { onQuery("") }) {
                            Text("✕")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {}
        }
        if (collection != SearchLogic.ALL) {
            item {
                InputChip(
                    selected = true,
                    onClick = onClearCollection,
                    label = { Text("🏷️ $collection") },
                    trailingIcon = { Text("✕") }
                )
            }
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SearchLogic.states(all)) { st ->
                    FilterChip(
                        selected = st == selectedState,
                        onClick = { onState(st) },
                        label = { Text(st) }
                    )
                }
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (shown.isEmpty()) "No temples match. Try another search."
                    else "${shown.size} temple${if (shown.size == 1) "" else "s"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                AssistChip(
                    onClick = onToggleSort,
                    label = { Text("Sort: ${if (sortByState) "State" else "Name A–Z"}") },
                )
            }
        }
        items(shown, key = { UserData.key(it) }) { t ->
            TempleCard(t, favs.contains(UserData.key(t)), { onToggleFav(t) }, { onOpen(t) })
        }
    }
}

@Composable
private fun SimpleListScreen(
    title: String, subtitle: String, temples: List<Temple>, emptyText: String,
    favs: Set<String>, onToggleFav: (Temple) -> Unit, onOpen: (Temple) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(4.dp))
                Text(if (temples.isEmpty()) emptyText else "${temples.size} temple${if (temples.size == 1) "" else "s"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        items(temples, key = { UserData.key(it) }) { t ->
            TempleCard(t, favs.contains(UserData.key(t)), { onToggleFav(t) }, { onOpen(t) })
        }
    }
}

// ---------- Groups ----------
@Composable
private fun GroupsScreen(all: List<Temple>, onPick: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text("🏷️ Temple groups", style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold)
                Text("Sacred collections — tap one to explore",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        items(SearchLogic.collections()) { col ->
            val n = remember(col) { SearchLogic.filter(all, "", "All", col).size }
            ElevatedCard(onClick = { onPick(col) }, shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier.size(52.dp).clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) { Text(GroupIcons[col] ?: "🛕", style = MaterialTheme.typography.headlineSmall) }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(col, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Text("$n temples", style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text("›", style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

// ---------- Temple card ----------
@Composable
private fun TempleCard(t: Temple, isFav: Boolean, onToggleFav: () -> Unit, onOpen: () -> Unit) {
    ElevatedCard(
        onClick = onOpen,
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth().animateContentSize()
    ) {
        Row(Modifier.padding(16.dp)) {
            Box(
                Modifier.size(52.dp).clip(CircleShape)
                    .background(AvatarColors[Math.abs(t.name.hashCode()) % AvatarColors.size]),
                contentAlignment = Alignment.Center
            ) {
                Text(t.name.take(1), color = Color.White,
                    style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(t.name, style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text("${t.city} • ${t.state}", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
                Text(t.deity, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatusPill(t)
                    if (t.tags.isNotEmpty()) {
                        Surface(shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.surfaceVariant) {
                            Text(t.tags.split("  -  ").first(),
                                Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text("🕐 ${t.hours}", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            IconButton(onClick = onToggleFav) {
                Text(if (isFav) "★" else "☆",
                    style = MaterialTheme.typography.headlineSmall,
                    color = if (isFav) Gold else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun StatusPill(t: Temple) {
    val st = statusNow(t)
    val bg = when (st) {
        OpenNow.Status.OPEN -> Color(0xFF2E8B57)
        OpenNow.Status.CLOSED -> Color(0xFFB23C32)
        else -> Color(0xFF8C8278)
    }
    Surface(shape = RoundedCornerShape(50), color = bg) {
        Text(OpenNow.label(st), Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall, color = Color.White,
            fontWeight = FontWeight.SemiBold)
    }
}

// ---------- Detail ----------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DetailScreen(t: Temple, isFav: Boolean, onBack: () -> Unit, onToggleFav: () -> Unit) {
    val context = LocalContext.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TextButton(onClick = onBack, contentPadding = PaddingValues(0.dp)) {
                Text("←")
                Spacer(Modifier.width(6.dp)); Text("Back")
            }
        }
        item {
            Surface(shape = RoundedCornerShape(28.dp), shadowElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()) {
                Column(
                    Modifier
                        .background(Brush.linearGradient(listOf(Maroon, Color(0xFFA03C19), Saffron)))
                        .padding(22.dp)
                ) {
                    Text("🛕", style = MaterialTheme.typography.displaySmall)
                    Text(t.name, style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold, color = Color.White)
                    Text("${t.city} • ${t.state}", style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFFFFEBD2), fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(10.dp))
                    StatusPill(t)
                }
            }
        }
        if (t.tags.isNotEmpty()) {
            item {
                DetailCard("GROUPS / COLLECTIONS") {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        t.tags.split("  -  ").forEach { tag ->
                            Surface(shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.surfaceVariant) {
                                Text("🏷️ $tag", Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        }
        item { DetailCard("DEITY") { BodyText(t.deity) } }
        item { DetailCard("🕐 OPENING / DARSHAN HOURS (approx)") { BodyText(t.hours) } }
        item { DetailCard("🪔 MAIN POOJAS / AARTIS") { BodyText(t.poojas) } }
        item { DetailCard("ℹ️ GOOD TO KNOW") { BodyText(t.note) } }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (!t.isCelestial) {
                    Button(
                        onClick = {
                            try {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(t.mapsUrl())))
                            } catch (e: Exception) {
                                Toast.makeText(context, "No maps app found", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.weight(1f).height(52.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("📍")
                        Spacer(Modifier.width(6.dp)); Text("Maps")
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
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("↗")
                    Spacer(Modifier.width(6.dp)); Text("Share")
                }
                OutlinedButton(
                    onClick = onToggleFav,
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(if (isFav) "★" else "☆",
                        color = if (isFav) Gold else LocalContentColor.current)
                    Spacer(Modifier.width(6.dp)); Text(if (isFav) "Saved" else "Save")
                }
            }
        }
        item {
            Surface(shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
                Text("⚠️ Timings are approximate and change on festivals — verify before visiting.",
                    Modifier.padding(14.dp), style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun DetailCard(title: String, content: @Composable () -> Unit) {
    ElevatedCard(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            content()
        }
    }
}

@Composable
private fun BodyText(s: String) {
    Text(s, style = MaterialTheme.typography.bodyLarge)
}
