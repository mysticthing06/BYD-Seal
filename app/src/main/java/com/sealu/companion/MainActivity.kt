package com.sealu.companion

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090D14)
private val Panel = Color(0xFF151D29)
private val Accent = Color(0xFF42D6C5)
private val Muted = Color(0xFF9BAABD)

private val pages = listOf("Genel Bakış", "Navigasyon", "Şarj", "Yolculuk", "Araç")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SealUApp() }
    }
}

@Composable
fun SealUApp() {
    var page by remember { mutableStateOf(pages.first()) }
    var destination by remember { mutableStateOf("") }
    val context = LocalContext.current

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Accent,
        onBackground = Color.White, onSurface = Color.White
    )) {
        BoxWithConstraints(Modifier.fillMaxSize().background(Bg)) {
            val wide = maxWidth >= 600.dp

            @Composable
            fun PageContent(modifier: Modifier = Modifier) {
                LazyColumn(
                    modifier = modifier,
                    contentPadding = PaddingValues(
                        start = 18.dp, end = 18.dp, top = 22.dp, bottom = 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("SEAL U", color = Accent, fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                                Text(page, color = Color.White, fontSize = 25.sp,
                                    fontWeight = FontWeight.Bold)
                            }
                            Surface(color = Panel, shape = RoundedCornerShape(50.dp)) {
                                Text("v0.6 PRO", color = Accent,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    fontSize = 11.sp)
                            }
                        }
                    }
                    when (page) {
                        "Genel Bakış" -> {
                            item { BatteryCard() }
                            item {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    MetricCard("Tahmini menzil", "385 km", Modifier.weight(1f))
                                    MetricCard("Tüketim", "17,2 kWh/100 km", Modifier.weight(1f))
                                }
                            }
                            item { InfoCard("Araç bağlantısı",
                                "Demo modu • BYD canlı telematik bağlantısı yapılandırılmadı",
                                Icons.Default.LinkOff) }
                            item { InfoCard("Sürüş özeti",
                                "Örnek kayıt: 24,6 km • Ortalama: 16,8 kWh/100 km",
                                Icons.Default.Timeline) }
                        }
                        "Navigasyon" -> {
                            item { InfoCard("Navigasyon",
                                "Hedefi girerek rotayı cihazındaki uyumlu harita uygulamasında aç.",
                                Icons.Default.Map) }
                            item {
                                OutlinedTextField(
                                    value = destination,
                                    onValueChange = { destination = it },
                                    modifier = Modifier.fillMaxWidth(),
                                    label = { Text("Adres veya yer adı") },
                                    placeholder = { Text("Örn. Ankara Esenboğa Havalimanı") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Accent,
                                        unfocusedBorderColor = Muted,
                                        focusedLabelColor = Accent,
                                        cursorColor = Accent
                                    )
                                )
                            }
                            item {
                                Button(
                                    enabled = destination.isNotBlank(),
                                    onClick = {
                                        val navUri = Uri.parse("google.navigation:q=" + Uri.encode(destination))
                                        val navIntent = Intent(Intent.ACTION_VIEW, navUri)
                                        try {
                                            context.startActivity(navIntent)
                                        } catch (_: Exception) {
                                            val mapsUri = Uri.parse(
                                                "https://www.google.com/maps/dir/?api=1&destination=" +
                                                    Uri.encode(destination)
                                            )
                                            context.startActivity(Intent(Intent.ACTION_VIEW, mapsUri))
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Accent, contentColor = Bg
                                    )
                                ) {
                                    Icon(Icons.Default.Navigation, contentDescription = null)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Rotayı haritada aç", fontWeight = FontWeight.Bold)
                                }
                            }
                            item { Disclaimer("Bu sürüm hedefi harita uygulamasına aktarır. Uygulama içi harita, canlı trafik, sesli yönlendirme ve EV şarj durağı optimizasyonu henüz entegre değildir.") }
                        }
                        "Şarj" -> {
                            item { BatteryCard() }
                            item { InfoCard("Şarj hedefi",
                                "Günlük hedef yüzdesini kullanımına göre belirleyebilirsin. Bu ekran araca komut göndermez.",
                                Icons.Default.BatteryChargingFull) }
                            item { MetricCard("Örnek şarj maliyeti", "Hesaplanmadı", Modifier.fillMaxWidth()) }
                            item { Disclaimer("Gerçek maliyet için tüketim ve elektrik tarifesi verileri gerekir. Bu sürüm şarjı uzaktan kontrol etmez.") }
                        }
                        "Yolculuk" -> {
                            item { InfoCard("Yolculuk planı",
                                "Rota ve mesafeyi harita uygulamasında kontrol et. Bu sürüm otomatik batarya tahmini yapmaz.",
                                Icons.Default.Route) }
                            item { MetricCard("Örnek tüketim", "17,2 kWh/100 km", Modifier.fillMaxWidth()) }
                            item { Disclaimer("Gösterilen değerler örnektir; araçtan otomatik okunmaz.") }
                        }
                        else -> {
                            item { InfoCard("BYD Seal U",
                                "Araç profili • Model ve donanım bilgileri bu başlangıç sürümünde örnek profildir.",
                                Icons.Default.DirectionsCar) }
                            item { InfoCard("Bağlantı durumu",
                                "Canlı araç verisi yok • Yetkili API veya uyumlu donanım gerekir.",
                                Icons.Default.BluetoothDisabled) }
                            item { InfoCard("Gizlilik",
                                "Bu sürüm araç hesabına bağlanmaz ve verileri harici sunucuya göndermez.",
                                Icons.Default.Security) }
                        }
                    }
                    item {
                        Text("SEAL U COMPANION • v0.6 • Demo/başlangıç sürümü",
                            color = Muted, fontSize = 10.sp)
                    }
                }
            }

            if (wide) {
                Row(Modifier.fillMaxSize()) {
                    NavigationRail(containerColor = Color(0xFF0D131D)) {
                        Spacer(Modifier.height(18.dp))
                        pages.forEachIndexed { index, label ->
                            NavigationRailItem(
                                selected = page == label,
                                onClick = { page = label },
                                icon = { PageIcon(index) },
                                label = { Text(label, fontSize = 10.sp) }
                            )
                        }
                    }
                    PageContent(Modifier.weight(1f).fillMaxHeight())
                }
            } else {
                Column(Modifier.fillMaxSize()) {
                    PageContent(Modifier.weight(1f).fillMaxWidth())
                    NavigationBar(containerColor = Color(0xFF0D131D)) {
                        pages.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = page == label,
                                onClick = { page = label },
                                icon = { PageIcon(index) },
                                label = { Text(label, fontSize = 9.sp) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PageIcon(index: Int) {
    val icon = when (index) {
        0 -> Icons.Default.Dashboard
        1 -> Icons.Default.Navigation
        2 -> Icons.Default.BatteryChargingFull
        3 -> Icons.Default.Route
        else -> Icons.Default.DirectionsCar
    }
    Icon(icon, contentDescription = pages[index])
}

@Composable
private fun BatteryCard() {
    Surface(color = Panel, shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("BATARYA", color = Muted, fontSize = 12.sp, letterSpacing = 1.5.sp)
                Icon(Icons.Default.BatteryFull, tint = Accent, contentDescription = null)
            }
            Row(verticalAlignment = Alignment.Bottom) {
                Text("%78", color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(10.dp))
                Text("örnek veri", color = Muted, fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 9.dp))
            }
            LinearProgressIndicator(
                progress = { .78f },
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = Accent, trackColor = Color(0xFF293545)
            )
            Text("Tahmini menzil: 385 km", color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun MetricCard(title: String, value: String, modifier: Modifier = Modifier) {
    Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = modifier) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = Muted, fontSize = 12.sp)
            Text(value, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    body: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = Accent, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
                Text(body, color = Muted, fontSize = 13.sp, lineHeight = 18.sp)
            }
        }
    }
}

@Composable
private fun Disclaimer(message: String) {
    Text(message, color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
}
