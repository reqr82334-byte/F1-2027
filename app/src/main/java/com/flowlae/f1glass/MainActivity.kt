package com.flowlae.f1glass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090B10)
private val Glass = Color(0x26FFFFFF)
private val Stroke = Color(0x35FFFFFF)
private val Red = Color(0xFFE10600)
private val Muted = Color(0xFF9BA3B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { F1App() }
    }
}

@Composable
fun F1App() {
    var tab by remember { mutableIntStateOf(0) }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Color(0xFF171B23), primary = Red,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Box(Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF242A35), Bg, Color(0xFF10131A)))
        )) {
            Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("F1 2027", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        Text("SEASON COMPANION", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    Text("BETA", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.border(1.dp, Red, RoundedCornerShape(20.dp)).padding(horizontal = 10.dp, vertical = 6.dp))
                }
                Spacer(Modifier.height(22.dp))
                Box(Modifier.weight(1f).fillMaxWidth()) {
                    when (tab) {
                        0 -> HomeScreen()
                        1 -> CalendarScreen()
                        else -> LeclercScreen()
                    }
                }
                NavigationBar(
                    containerColor = Color(0xB8141820),
                    modifier = Modifier.padding(bottom = 14.dp).border(1.dp, Stroke, RoundedCornerShape(24.dp))
                ) {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 },
                        icon = { Icon(Icons.Rounded.Home, null) }, label = { Text("Главная") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 },
                        icon = { Icon(Icons.Rounded.CalendarMonth, null) }, label = { Text("Календарь") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 },
                        icon = { Icon(Icons.Rounded.Person, null) }, label = { Text("Леклер") })
                }
            }
        }
    }
}

@Composable
private fun GlassCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth()
            .background(Glass, RoundedCornerShape(26.dp))
            .border(1.dp, Stroke, RoundedCornerShape(26.dp))
            .padding(18.dp),
        content = content
    )
}

@Composable
fun HomeScreen() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
        item {
            GlassCard {
                Text("КАЛЕНДАРЬ СЕЗОНА", color = Muted, fontSize = 10.sp, letterSpacing = 1.8.sp)
                Spacer(Modifier.height(10.dp))
                Text("СЕЗОН 2027", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.ExtraBold)
                Text("Ожидаем подтверждённое расписание FIA", color = Muted, fontSize = 11.sp)
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TimeUnit("ДНЕЙ", "—", Modifier.weight(1f))
                    TimeUnit("ЧАСОВ", "—", Modifier.weight(1f))
                    TimeUnit("МИНУТ", "—", Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Text("Обратный отсчёт появится после загрузки официальной даты следующей сессии.", color = Muted, fontSize = 10.sp)
            }
        }
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("CHARLES LECLERC", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("SCUDERIA FERRARI", color = Red, fontWeight = FontWeight.Bold, fontSize = 10.sp, letterSpacing = 1.sp)
                    }
                    Text("16", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Black)
                }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Stat("ОЧКИ", "—")
                    Stat("ПОЗИЦИЯ", "—")
                    Stat("ПОБЕДЫ", "—")
                }
                Spacer(Modifier.height(12.dp))
                Text("Сезонные данные появятся после подключения источника результатов.", color = Muted, fontSize = 10.sp)
            }
        }
        item {
            GlassCard {
                Text("ПРОГНОЗ ПОБЕДЫ", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(6.dp))
                Text("— %", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Black)
                Text("Пока нет подтверждённых данных для расчёта.", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun TimeUnit(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Color(0x30000000), RoundedCornerShape(15.dp)).padding(12.dp)) {
        Text(value, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Muted, fontSize = 9.sp)
    }
}
@Composable
private fun Stat(label: String, value: String) {
    Column {
        Text(value, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Muted, fontSize = 9.sp)
    }
}

@Composable
fun CalendarScreen() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
        item { Text("КАЛЕНДАРЬ СЕЗОНА", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp) }
        item {
            GlassCard {
                Text("РАСПИСАНИЕ 2027", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.height(8.dp))
                Text("Даты этапов и сессий пока не загружены из подтверждённого источника. Здесь появится календарь FIA: практики, квалификации, спринты и гонки.", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun LeclercScreen() {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        GlassCard {
            Text("CHARLES LECLERC", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
            Text("FERRARI · #16", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(20.dp))
            Text("СЕЗОН 2027", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Stat("ОЧКИ", "—")
                Stat("МЕСТО", "—")
                Stat("ПОДИУМЫ", "—")
            }
        }
        GlassCard {
            Text("LIVE TIMING", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
            Spacer(Modifier.height(8.dp))
            Text("Нет активной сессии", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Во время практики, квалификации, спринта или гонки здесь появятся позиция, круг и отставание.", color = Muted, fontSize = 11.sp)
        }
        GlassCard {
            Text("ВЕРОЯТНОСТЬ ПОБЕДЫ", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
            Text("— %", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Black)
            Text("Модель прогноза будет учитывать темп машины, квалификацию, трассу, погоду и форму пилота. Не является гарантией результата.", color = Muted, fontSize = 11.sp)
        }
    }
}
