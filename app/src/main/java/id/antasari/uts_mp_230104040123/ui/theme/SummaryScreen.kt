package id.antasari.uts_mp_230104040123.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SummaryScreen(
    navController: NavController,
    nama: String,
    kelas: String,
    hobi: String,
    isDark: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    var darkMode by remember { mutableStateOf(isDark) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text("Ringkasan Profil", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
        Spacer(Modifier.height(16.dp))

        Text("Nama: $nama")
        Text("Kelas: $kelas")
        Text("Hobi: $hobi")

        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Aktifkan Mode Gelap")
            Spacer(Modifier.width(8.dp))
            Switch(
                checked = darkMode,
                onCheckedChange = {
                    darkMode = it
                    onThemeChange(it) // 🔥 update global state
                }
            )
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { navController.navigate("saved") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan ke Perangkat")
        }
    }
}
