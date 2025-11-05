package id.antasari.uts_mp_230104040123.data

import android.content.Context
import android.content.SharedPreferences

data class ProfileData(
    val nama: String = "",
    val kelas: String = "",
    val hobi: String = "",
    val darkMode: Boolean = false
)

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("profile_prefs", Context.MODE_PRIVATE)

    fun saveData(nama: String, kelas: String, hobi: String, darkMode: Boolean) {
        prefs.edit()
            .putString("nama", nama)
            .putString("kelas", kelas)
            .putString("hobi", hobi)
            .putBoolean("darkMode", darkMode)
            .apply()
    }

    fun getData(): ProfileData {
        return ProfileData(
            nama = prefs.getString("nama", "") ?: "",
            kelas = prefs.getString("kelas", "") ?: "",
            hobi = prefs.getString("hobi", "") ?: "",
            darkMode = prefs.getBoolean("darkMode", false)
        )
    }
}
