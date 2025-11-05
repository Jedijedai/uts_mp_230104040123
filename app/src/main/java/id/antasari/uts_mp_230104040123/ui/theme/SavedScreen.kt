package id.antasari.uts_mp_230104040123.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040123.data.PreferencesManager

@Composable
fun SavedScreen(navController: NavController) {
    val context = navController.context
    val pref = remember { PreferencesManager(context) }
    val data = pref.getData()

    Column(modifier = Modifier.padding(24.dp)) {
        Text("Pengaturan Tersimpan", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
        Spacer(Modifier.height(16.dp))

        if (data.nama.isEmpty()) {
            Text("Belum ada data, silakan isi profil dulu.")
        } else {
            Text("Nama: ${data.nama}")
            Text("Kelas: ${data.kelas}")
            Text("Hobi: ${data.hobi}")
            Text("Mode Gelap: ${if (data.darkMode) "Ya" else "Tidak"}")
        }

        Spacer(Modifier.height(24.dp))
        Button(onClick = { navController.navigate("form") }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali ke Form")
        }
    }
}
