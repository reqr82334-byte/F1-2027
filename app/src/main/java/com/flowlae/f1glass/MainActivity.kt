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
                    Text("●", color = Red, fontSize = 16.sp)
                    Text("  LIVE", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(22.dp))
                when (tab) {
                    0 -> HomeScreen()
                    1 -> CalendarScreen()
                    else -> LeclercScreen()
                }
                Spacer(Modifier.weight(1f))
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
                Text("СЛЕДУЮЩИЙ ЭТАП", color = Muted, fontSize = 10.sp, letterSpacing = 1.8.sp)
                Spacer(Modifier.height(10.dp))
                Text("BAHRAIN GRAND PRIX", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.ExtraBold)
                Text("12–14 МАРТА 2027 · SAKHIR", color = Muted, fontSize = 11.sp)
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TimeUnit("ДНЕЙ", "—")
                    TimeUnit("ЧАСОВ", "—")
                    TimeUnit("МИНУТ", "—")
                }
                Spacer(Modifier.height(8.dp))
                Text("Таймер подключится к расписанию и часовому поясу телефона.", color = Muted, fontSize = 10.sp)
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
private fun TimeUnit(label: String, value: String) {
    Column(Modifier.weight(1f).background(Color(0x30000000), RoundedCornerShape(15.dp)).padding(12.dp)) {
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
    val races = listOf(
        "14 МАРТА" to "Бахрейн · Сахир",
        "21 МАРТА" to "Саудовская Аравия · Джидда",
        "4 АПРЕЛЯ" to "Австралия · Мельбурн",
        "11 АПРЕЛЯ" to "Япония · Сузука",
        "18 АПРЕЛЯ" to "Китай · Шанхай",
        "2 МАЯ" to "Майами · США",
        "23 МАЯ" to "Канада · Монреаль",
        "6 ИЮНЯ" to "Монако · Монте-Карло",
        "20 ИЮНЯ" to "Португалия",
        "4 ИЮЛЯ" to "Великобритания · Сильверстоун",
        "11 ИЮЛЯ" to "Австрия · Шпильберг",
        "25 ИЮЛЯ" to "Бельгия · Спа-Франкоршам",
        "1 АВГУСТА" to "Венгрия · Будапешт",
        "5 СЕНТЯБРЯ" to "Италия · Монца",
        "12 СЕНТЯБРЯ" to "Испания · Мадрид",
        "26 СЕНТЯБРЯ" to "Азербайджан · Баку",
        "3 ОКТЯБРЯ" to "Турция · Стамбул",
        "10 ОКТЯБРЯ" to "Сингапур · Марина-Бэй",
        "24 ОКТЯБРЯ" to "США · Остин",
        "31 ОКТЯБРЯ" to "Мексика · Мехико",
        "7 НОЯБРЯ" to "Сан-Паулу · Бразилия",
        "20 НОЯБРЯ" to "Лас-Вегас · США",
        "5 ДЕКАБРЯ" to "Катар · Лусаил",
        "12 ДЕКАБРЯ" to "Абу-Даби · Яс-Марина"
    )
    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
        item { Text("КАЛЕНДАРЬ СЕЗОНА", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp) }
        items(races.size) { i ->
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("%02d".format(i + 1), color = Red, fontSize = 19.sp, fontWeight = FontWeight.Black)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(races[i].second, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("ГОНКА · ${races[i].first} 2027", color = Muted, fontSize = 10.sp)
                    }
                }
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
