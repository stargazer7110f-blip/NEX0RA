package com.nexora.client

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090D18)
private val Panel = Color(0xFF131B2D)
private val Accent = Color(0xFF6D8CFF)
private val Muted = Color(0xFF9AA8C4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexoraApp() }
    }
}

@Composable
fun NexoraApp() {
    var page by remember { mutableStateOf("Главная") }
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = Panel
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().background(Background)
                .padding(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("☾", color = Accent, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("NEXORA", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
                    Text("MOBILE CLIENT  •  v0.1.0", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                }
            }
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Главная", "Визуалы", "Моды", "Настройки").forEach {
                    val selected = page == it
                    Box(
                        Modifier.weight(1f)
                            .background(if (selected) Accent.copy(alpha = .22f) else Panel, RoundedCornerShape(12.dp))
                            .clickable { page = it }.padding(vertical = 11.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(it, color = if (selected) Color.White else Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
            when (page) {
                "Главная" -> HomePage()
                "Визуалы" -> VisualPage()
                "Моды" -> ModsPage()
                else -> SettingsPage()
            }
            Spacer(Modifier.weight(1f))
            Text("UNOFFICIAL COMMUNITY PROJECT • NOT AFFILIATED WITH MOJANG, MICROSOFT OR LUNAR CLIENT",
                color = Muted, fontSize = 8.sp)
        }
    }
}

@Composable
fun HomePage() {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Добро пожаловать.", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Твой Minecraft. Твои настройки.", color = Muted, fontSize = 14.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Text("GAME PROFILE", color = Accent, fontSize = 11.sp, letterSpacing = 2.sp)
                Spacer(Modifier.height(8.dp))
                Text("Minecraft Java Edition", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("Версия 1.21.11 • Fabric — планируется", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(18.dp))
                Button(onClick = {}, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Запуск будет доступен после интеграции лаунчера")
                }
            }
        }
        InfoTile("Устройство", "Realme GT 7 • профиль производительности")
        InfoTile("Статус проекта", "Начальная оболочка • v0.1.0")
    }
}

@Composable
fun VisualPage() {
    val items = listOf("FPS counter", "Координаты", "Координаты направления", "Настраиваемый HUD", "Индикатор CPS")
    var states by remember { mutableStateOf(items.associateWith { it == "FPS counter" }) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageTitle("Визуальные функции", "Только отображение информации, без игровых преимуществ.")
        items.forEach { item ->
            Row(
                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(item, color = Color.White, modifier = Modifier.weight(1f))
                Switch(checked = states[item] == true, onCheckedChange = { v -> states = states + (item to v) })
            }
        }
        Text("Демонстрационные переключатели: они пока не подключены к игре.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun ModsPage() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageTitle("Менеджер модов", "Подготовка к импорту Fabric-модификаций.")
        InfoTile("Формат", ".jar (Fabric)")
        InfoTile("Каталог", "Будет добавлен после интеграции файлового доступа")
        OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.FolderOpen, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Импорт модов — скоро")
        }
        Text("Добавлять следует только совместимые с Minecraft 1.21.11 и выбранной версией Fabric моды из доверенных источников.",
            color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun SettingsPage() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageTitle("Настройки", "Начальный профиль для Realme GT 7.")
        InfoTile("Оперативная память", "12 ГБ физической RAM")
        InfoTile("Память Minecraft", "Начать с 3 ГБ; проверить стабильность")
        InfoTile("FPS", "Автоматически / настраиваемый лимит — позже")
        InfoTile("Графика", "Профили появятся после подключения игры")
    }
}

@Composable
fun PageTitle(title: String, subtitle: String) {
    Text(title, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
    Text(subtitle, color = Muted, fontSize = 12.sp)
}

@Composable
fun InfoTile(title: String, value: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp)) {
        Text(title.uppercase(), color = Accent, fontSize = 10.sp, letterSpacing = 1.sp)
        Spacer(Modifier.height(5.dp))
        Text(value, color = Color.White, fontSize = 14.sp)
    }
}
