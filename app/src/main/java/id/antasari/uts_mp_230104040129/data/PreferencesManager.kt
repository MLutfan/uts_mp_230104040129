package id.antasari.uts_mp_230104040129.data

import android.content.Context
import android.content.SharedPreferences

// (Opsional) Data class untuk membungkus data agar lebih rapi saat dibaca
data class ProfileData(
    val nama: String,
    val kelas: String,
    val hobi: String,
    val isDarkMode: Boolean
)

/**
 * Class ini bertanggung jawab untuk semua operasi SharedPreferences.
 * Membutuhkan 'context' untuk bisa mengakses penyimpanan perangkat.
 */
class PreferencesManager(context: Context) {

    // Nama file SharedPreferences. Dibuat private agar hanya class ini yang tahu.
    private val prefsName = "UserProfilePrefs"

    // Objek SharedPreferences yang sebenarnya.
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(prefsName, Context.MODE_PRIVATE)

    // 'companion object' adalah tempat untuk menyimpan konstanta (static final di Java)
    // Ini adalah KUNCI (key) untuk setiap data yang kita simpan.
    companion object {
        const val KEY_NAMA = "KEY_NAMA"
        const val KEY_KELAS = "KEY_KELAS"
        const val KEY_HOBI = "KEY_HOBI"
        const val KEY_IS_DARK_MODE = "KEY_IS_DARK_MODE"
    }

    /**
     * Menyimpan semua data profil ke SharedPreferences.
     */
    fun saveData(nama: String, kelas: String, hobi: String, isDarkMode: Boolean) {
        // 'edit()' memulai mode "tulis"
        val editor = sharedPreferences.edit()

        // Menulis data satu per satu
        editor.putString(KEY_NAMA, nama)
        editor.putString(KEY_KELAS, kelas)
        editor.putString(KEY_HOBI, hobi)

        // Menyimpan status mode gelap
        editor.putBoolean(KEY_IS_DARK_MODE, isDarkMode)

        // 'apply()' menyimpan perubahan. (Gunakan 'apply()' BUKAN 'commit()')
        // 'apply()' berjalan di background dan lebih cepat.
        editor.apply()
    }

    /**
     * Membaca semua data profil dari SharedPreferences.
     * Mengembalikan objek ProfileData.
     * Jika tidak ada data, mengembalikan nilai default.
     */
    fun loadData(): ProfileData {
        // Kita tidak perlu 'edit()' karena kita only "membaca"

        // 'getString' dan 'getBoolean' butuh 2 parameter:
        // 1. Kunci (key) data yang mau diambil.
        // 2. Nilai default (jika data dengan kunci itu tidak ditemukan).

        // Jika tidak ada data, kembalikan string kosong ""
        val nama = sharedPreferences.getString(KEY_NAMA, "") ?: ""
        val kelas = sharedPreferences.getString(KEY_KELAS, "") ?: ""
        val hobi = sharedPreferences.getString(KEY_HOBI, "") ?: ""
        // Jika tidak ada data, kembalikan default 'false'
        val isDarkMode = sharedPreferences.getBoolean(KEY_IS_DARK_MODE, false)

        // Mengembalikan data dalam bentuk objek ProfileData yang rapi
        return ProfileData(nama, kelas, hobi, isDarkMode)
    }
    fun saveDarkMode(isDark: Boolean) {
        sharedPreferences.edit()
            .putBoolean(KEY_IS_DARK_MODE, isDark)
            .apply()
    }

    fun loadDarkMode(): Boolean? {
        // Cek apakah kuncinya ada. Jika tidak ada, kembalikan null
        if (!sharedPreferences.contains(KEY_IS_DARK_MODE)) {
            return null
        }
        // Jika kuncinya ada, kembalikan nilainya
        return sharedPreferences.getBoolean(KEY_IS_DARK_MODE, false)
    }
    /**
     * (Opsional) Fungsi untuk menghapus data jika diperlukan, misal saat logout
     */
    fun clearData() {
        val editor = sharedPreferences.edit()
        editor.clear()
        editor.apply()
    }
}