package id.antasari.uts_mp_230104040129

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import id.antasari.uts_mp_230104040129.data.PreferencesManager
import id.antasari.uts_mp_230104040129.navigation.AppNavigation
import id.antasari.uts_mp_230104040129.ui.theme.Uts_mp_230104040129Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // --- LOGIKA STATE MODE GELAP DIMULAI DI SINI ---

            // 1. Ambil konteks untuk Preferences
            val context = LocalContext.current

            // 2. Buat objek PreferencesManager (diingat)
            val prefsManager = remember { PreferencesManager(context) }

            // 3. Cek tema default HP (sebagai fallback)
            val systemIsDark = isSystemInDarkTheme()

            // 4. Muat preferensi TERSIMPAN (bisa true, false, atau null)
            val savedDarkMode = remember { prefsManager.loadDarkMode() }

            // 5. Buat STATE UTAMA.
            // Gunakan settingan tersimpan (savedDarkMode),
            // TAPI jika null (belum pernah diset), gunakan settingan HP (systemIsDark)
            var isDarkMode by remember {
                mutableStateOf(savedDarkMode ?: systemIsDark)
            }

            // 6. Buat FUNGSI PENGUBAH.
            // Ini akan kita teruskan ke Screen 2.
            val onThemeChange = { isDark: Boolean ->
                isDarkMode = isDark // 1. Ubah state (memicu recompose)
                prefsManager.saveDarkMode(isDark) // 2. Simpan pilihan baru
            }

            // --- AKHIR LOGIKA STATE ---


            // 7. Terapkan state 'isDarkMode' ke Tema.
            // Tema sekarang 'dipaksa' mengikuti state kita, BUKAN settingan HP lagi.
            Uts_mp_230104040129Theme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    // 8. Teruskan state dan fungsi pengubah ke Navigasi
                    AppNavigation(
                        navController = navController,
                        isDarkMode = isDarkMode,
                        onThemeChange = onThemeChange
                    )
                }
            }
        }
    }
}