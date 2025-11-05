package id.antasari.uts_mp_230104040123

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.antasari.uts_mp_230104040123.data.PreferencesManager
import id.antasari.uts_mp_230104040123.ui.*
import id.antasari.uts_mp_230104040123.ui.theme.ProfileAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pref = PreferencesManager(this)
        setContent {
            // Ambil nilai awal dari SharedPreferences
            var darkTheme by remember { mutableStateOf(pref.getData().darkMode) }

            ProfileAppTheme(darkTheme = darkTheme) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()

                    NavHost(navController, startDestination = "form") {
                        composable("form") { FormScreen(navController) }
                        composable("summary/{nama}/{kelas}/{hobi}") { backStackEntry ->
                            val nama = backStackEntry.arguments?.getString("nama") ?: ""
                            val kelas = backStackEntry.arguments?.getString("kelas") ?: ""
                            val hobi = backStackEntry.arguments?.getString("hobi") ?: ""
                            SummaryScreen(
                                navController = navController,
                                nama = nama,
                                kelas = kelas,
                                hobi = hobi,
                                isDark = darkTheme,
                                onThemeChange = { isDark ->
                                    darkTheme = isDark
                                    pref.saveData(nama, kelas, hobi, isDark) // simpan status
                                }
                            )
                        }
                        composable("saved") { SavedScreen(navController) }
                    }
                }
            }
        }
    }
}
