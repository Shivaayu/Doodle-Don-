package com.doodledon.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF202020)
private val Paper = Color(0xFFFFFDF8)
private val Accent = Color(0xFFFFC857)
private val Muted = Color(0xFF77736C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DoodleDonApp() }
    }
}

enum class Page { HOME, PLAY, CREATE, JOIN, PROFILE, CUSTOMISE, LEADERBOARD, SETTINGS }

@Composable
fun DoodleDonApp() {
    var page by remember { mutableStateOf(Page.HOME) }
    var playerName by remember { mutableStateOf("Doodle Player") }
    var roomCode by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Ink,
            onPrimary = Color.White,
            secondary = Accent,
            background = Paper,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Paper,
            topBar = {
                if (page != Page.HOME) {
                    TopAppBarSimple(title = pageTitle(page), onBack = { page = Page.HOME })
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when (page) {
                    Page.HOME -> HomeScreen(
                        playerName,
                        onPlay = { page = Page.PLAY },
                        onProfile = { page = Page.PROFILE },
                        onCustomise = { page = Page.CUSTOMISE },
                        onLeaderboard = { page = Page.LEADERBOARD },
                        onSettings = { page = Page.SETTINGS }
                    )
                    Page.PLAY -> PlayScreen(
                        onCreate = { page = Page.CREATE },
                        onJoin = { page = Page.JOIN },
                        onQuickPlay = { notice = "Quick Play will be connected to the multiplayer service in a later milestone." }
                    )
                    Page.CREATE -> InfoScreen(
                        title = "Create a room",
                        body = "Private multiplayer rooms will support up to 10 players. Room creation will be connected to the authoritative game server in the multiplayer milestone.",
                        action = "Back to Play",
                        onAction = { page = Page.PLAY }
                    )
                    Page.JOIN -> Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Join a room", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
                        OutlinedTextField(
                            value = roomCode,
                            onValueChange = { roomCode = it.take(8).uppercase() },
                            label = { Text("Room code") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = { notice = if (roomCode.isBlank()) "Enter a room code first." else "Room-code validation will be connected to the multiplayer server in the next milestone." },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Continue") }
                    }
                    Page.PROFILE -> ProfileScreen(playerName, onNameChange = { playerName = it })
                    Page.CUSTOMISE -> InfoScreen("Customisation", "Avatar colours, faces, hats and outfits will be added here. The first release will use lightweight original 2D artwork.", "Back to Home") { page = Page.HOME }
                    Page.LEADERBOARD -> InfoScreen("Leaderboard", "Global rankings will appear here once player accounts and the game backend are connected.", "Back to Home") { page = Page.HOME }
                    Page.SETTINGS -> InfoScreen("Settings", "Sound, vibration, language and accessibility settings will be implemented in the settings milestone.", "Back to Home") { page = Page.HOME }
                }

                if (notice.isNotBlank()) {
                    AlertDialog(
                        onDismissRequest = { notice = "" },
                        confirmButton = { TextButton(onClick = { notice = "" }) { Text("OK") } },
                        title = { Text("DOODLE DON") },
                        text = { Text(notice) }
                    )
                }
            }
        }
    }
}

@Composable
fun TopAppBarSimple(title: String, onBack: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Paper).padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") }
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Ink)
    }
}

fun pageTitle(page: Page) = when (page) {
    Page.PLAY -> "Play Online"
    Page.CREATE -> "Create Room"
    Page.JOIN -> "Join Room"
    Page.PROFILE -> "Your Profile"
    Page.CUSTOMISE -> "Customisation"
    Page.LEADERBOARD -> "Leaderboard"
    Page.SETTINGS -> "Settings"
    else -> "DOODLE DON"
}

@Composable
fun HomeScreen(
    playerName: String,
    onPlay: () -> Unit,
    onProfile: () -> Unit,
    onCustomise: () -> Unit,
    onLeaderboard: () -> Unit,
    onSettings: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(top = 28.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Box(
                Modifier.size(88.dp).background(Accent, CircleShape),
                contentAlignment = Alignment.Center
            ) { Text("✎", fontSize = 48.sp, color = Ink, fontWeight = FontWeight.Bold) }
            Spacer(Modifier.height(10.dp))
            Text("DOODLE DON", fontSize = 32.sp, fontWeight = FontWeight.Black, color = Ink, letterSpacing = 1.5.sp)
            Text("DRAW. GUESS. RULE.", fontSize = 12.sp, color = Muted, letterSpacing = 2.sp)
            Spacer(Modifier.height(8.dp))
            Text("Hey, $playerName!", fontSize = 16.sp, color = Muted)
        }
        item {
            Button(
                onClick = onPlay,
                modifier = Modifier.fillMaxWidth().height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Ink)
            ) { Text("PLAY ONLINE", fontWeight = FontWeight.Bold, fontSize = 16.sp) }
        }
        item { MenuTile("Your Profile", "Name and player identity", Icons.Default.Person, onProfile) }
        item { MenuTile("Customisation", "Make your doodle yours", Icons.Default.Palette, onCustomise) }
        item { MenuTile("Leaderboard", "See who's ruling the room", Icons.Default.EmojiEvents, onLeaderboard) }
        item { MenuTile("Settings", "Game preferences", Icons.Default.Settings, onSettings) }
        item {
            Text("CLASSIC MODE • COMING TO THE LOBBY", fontSize = 10.sp, color = Muted, letterSpacing = 1.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun MenuTile(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(44.dp).background(Color(0xFFFFF1CE), CircleShape), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = Ink)
        }
        Column(Modifier.weight(1f).padding(start = 12.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = Ink)
            Text(subtitle, fontSize = 12.sp, color = Muted)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Muted)
    }
}

@Composable
fun PlayScreen(onCreate: () -> Unit, onJoin: () -> Unit, onQuickPlay: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Choose how to play", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("Classic drawing and guessing for up to 10 players.", color = Muted)
        Button(onClick = onQuickPlay, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("QUICK PLAY") }
        OutlinedButton(onClick = onCreate, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("CREATE ROOM") }
        OutlinedButton(onClick = onJoin, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("JOIN WITH CODE") }
    }
}

@Composable
fun ProfileScreen(name: String, onNameChange: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Player profile", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("Choose the display name shown to other players.", color = Muted)
        OutlinedTextField(
            value = name,
            onValueChange = { onNameChange(it.take(18)) },
            label = { Text("Display name (max 18 characters)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text("Guest profile • Local preview", fontSize = 12.sp, color = Muted)
    }
}

@Composable
fun InfoScreen(title: String, body: String, action: String, onAction: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(title, fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(body, fontSize = 15.sp, color = Muted, lineHeight = 23.sp)
        OutlinedButton(onClick = onAction) { Text(action) }
    }
}
