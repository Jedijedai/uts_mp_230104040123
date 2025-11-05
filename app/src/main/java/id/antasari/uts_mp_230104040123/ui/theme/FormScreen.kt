package id.antasari.uts_mp_230104040123.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun FormScreen(navController: NavController) {
    var nama by remember { mutableStateOf("") }
    var kelas by remember { mutableStateOf("") }
    var hobi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Form Profil",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(20.dp))

        OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Lengkap") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = kelas, onValueChange = { kelas = it }, label = { Text("Kelas") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = hobi, onValueChange = { hobi = it }, label = { Text("Hobi") }, modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if (nama.isNotEmpty() && kelas.isNotEmpty() && hobi.isNotEmpty()) {
                    navController.navigate("summary/$nama/$kelas/$hobi")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan & Lanjut")
        }
    }
}
