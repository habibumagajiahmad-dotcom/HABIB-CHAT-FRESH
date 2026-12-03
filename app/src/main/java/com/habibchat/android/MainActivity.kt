package com.habibchat.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF087F5B)
private val Pale = Color(0xFFEAF7F1)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HabibChatApp() }
    }
}

@Composable
fun HabibChatApp() {
    var tab by remember { mutableStateOf("Chats") }
    var openChat by remember { mutableStateOf<String?>(null) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Green, background = Color(0xFFF7FAF8))) {
        if (openChat != null) {
            ChatScreen(openChat!!, { openChat = null })
        } else {
            Scaffold(
                topBar = {
                    Column(Modifier.fillMaxWidth().background(Green).padding(18.dp)) {
                        Text("HABIB CHAT", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        Text("Saƙonni cikin sauƙi", color = Color.White)
                    }
                },
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(tab == "Chats", { tab = "Chats" }, icon = { Icon(Icons.Default.Chat, null) }, label = { Text("Chats") })
                        NavigationBarItem(tab == "Groups", { tab = "Groups" }, icon = { Icon(Icons.Default.Groups, null) }, label = { Text("Groups") })
                        NavigationBarItem(tab == "Profile", { tab = "Profile" }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Profile") })
                    }
                }
            ) { pad ->
                when (tab) {
                    "Chats" -> ChatsHome(Modifier.padding(pad), { openChat = it })
                    "Groups" -> InfoPage(Modifier.padding(pad), "Groups", "Rukunin tattaunawa za su bayyana a nan.")
                    else -> InfoPage(Modifier.padding(pad), "Profile", "Bayanan asusunka za su bayyana a nan.")
                }
            }
        }
    }
}

@Composable
private fun ChatsHome(modifier: Modifier, onOpen: (String) -> Unit) {
    val names = listOf("Habib Chat Support", "Aboki", "Family Group", "Study Group")
    Column(modifier.fillMaxSize().background(Color(0xFFF7FAF8)).padding(16.dp)) {
        Text("Saƙonninka", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Color(0xFF18352B))
        Spacer(Modifier.height(8.dp))
        Text("Wannan sigar farko ce. Za a haɗa ta da sabar saƙonni a mataki na gaba.", color = Color.Gray, fontSize = 13.sp)
        Spacer(Modifier.height(14.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(names) { name ->
                Row(
                    Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp))
                        .clickable { onOpen(name) }.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(46.dp).background(Pale, CircleShape), contentAlignment = Alignment.Center) {
                        Text(name.take(1), color = Green, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(name, fontWeight = FontWeight.SemiBold)
                        Text("Danna domin buɗe hira", color = Color.Gray, fontSize = 12.sp)
                    }
                    Text("›", color = Green, fontSize = 26.sp)
                }
            }
        }
    }
}

@Composable
private fun ChatScreen(name: String, onBack: () -> Unit) {
    var draft by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf<String>()) }
    Column(Modifier.fillMaxSize().background(Color(0xFFF2F7F4))) {
        Row(Modifier.fillMaxWidth().background(Green).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("‹", color = Color.White, fontSize = 30.sp, modifier = Modifier.clickable { onBack() })
            Spacer(Modifier.width(14.dp))
            Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
        Column(Modifier.weight(1f).fillMaxWidth().padding(14.dp)) {
            Text("Wannan hira ta gwaji ce. Saƙonni suna nan a wayarka kawai a wannan sigar.", color = Color.Gray, fontSize = 13.sp)
            messages.forEach { msg ->
                Text(msg, Modifier.align(Alignment.End).padding(vertical = 4.dp)
                    .background(Pale, RoundedCornerShape(14.dp)).padding(12.dp))
            }
        }
        Row(Modifier.fillMaxWidth().background(Color.White).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(draft, { draft = it }, Modifier.weight(1f), placeholder = { Text("Rubuta saƙo...") }, singleLine = true)
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = { if (draft.isNotBlank()) { messages = messages + draft.trim(); draft = "" } },
                modifier = Modifier.background(Green, CircleShape)) {
                Icon(Icons.Default.Send, "Aika", tint = Color.White)
            }
        }
    }
}

@Composable
private fun InfoPage(modifier: Modifier, title: String, detail: String) {
    Column(modifier.fillMaxSize().background(Color(0xFFF7FAF8)).padding(24.dp),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Green)
        Spacer(Modifier.height(8.dp))
        Text(detail, color = Color.Gray)
    }
}
