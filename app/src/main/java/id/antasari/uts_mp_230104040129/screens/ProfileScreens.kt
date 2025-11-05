package id.antasari.uts_mp_230104040129.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040129.data.PreferencesManager

// ===================================================================
// SCREEN 1: FORM PROFIL
// ===================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileFormScreen(navController: NavController) {
    // State untuk menyimpan input pengguna
    var nama by remember { mutableStateOf("") }
    var kelas by remember { mutableStateOf("") }
    var hobi by remember { mutableStateOf("") }

    // State untuk validasi form
    val isButtonEnabled = nama.isNotBlank() && kelas.isNotBlank() && hobi.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Form Profil Mahasiswa") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween // Mendorong tombol ke bawah
        ) {
            Column {
                Text(
                    text = "Silakan isi data diri Anda dengan lengkap untuk melanjutkan.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // Input Nama
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Lengkap") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Input Kelas
                OutlinedTextField(
                    value = kelas,
                    onValueChange = { kelas = it },
                    label = { Text("Kelas") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Input Hobi
                OutlinedTextField(
                    value = hobi,
                    onValueChange = { hobi = it },
                    label = { Text("Hobi") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
                )
            }

            // Tombol Simpan
            Button(
                onClick = {
                    // Navigasi ke Screen 2 dengan mengirim data
                    navController.navigate("profileSummary/$nama/$kelas/$hobi")
                },
                enabled = isButtonEnabled, // Tombol aktif/nonaktif
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Simpan & Lanjut")
            }
        }
    }
}

// ===================================================================
// SCREEN 2: RINGKASAN PROFIL
// ===================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSummaryScreen(
    // Data dari Screen 1
    nama: String,
    kelas: String,
    hobi: String,
    navController: NavController,
    // State & Fungsi dari MainActivity
    isDarkMode: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ringkasan Profil") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.SpaceBetween // Mendorong tombol ke bawah
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Berikut adalah data yang Anda masukkan:",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // Menampilkan data
                Text(text = "Nama: $nama", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Kelas: $kelas", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Hobi: $hobi", style = MaterialTheme.typography.bodyLarge)

                Spacer(modifier = Modifier.height(32.dp))

                // Baris untuk Toggle Mode Gelap
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Aktifkan Mode Gelap",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    // Switch ini sekarang dikontrol oleh MainActivity
                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = onThemeChange, // Memanggil fungsi dari MainActivity
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                        )
                    )
                }
            }

            // Tombol Simpan
            Button(
                onClick = {
                    val prefsManager = PreferencesManager(context)
                    // Menyimpan semua data (termasuk status mode gelap terakhir)
                    prefsManager.saveData(nama, kelas, hobi, isDarkMode)

                    Toast.makeText(context, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()

                    // Navigasi ke Screen 3
                    navController.navigate("savedSettings") {
                        // Hapus tumpukan navigasi sampai ke form awal
                        popUpTo("profileForm")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(50.dp)
            ) {
                Text("Simpan ke Perangkat")
            }
        }
    }
}

// ===================================================================
// SCREEN 3: PENGATURAN TERSIMPAN
// ===================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedSettingsScreen(navController: NavController) {

    val context = LocalContext.current
    // Muat data dari SharedPreferences saat screen pertama kali dibuka
    val profileData = remember { PreferencesManager(context).loadData() }

    // Cek apakah data ada
    val hasData = profileData.nama.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan Tersimpan") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween, // Mendorong tombol ke bawah
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (hasData) {
                // --- TAMPILKAN DATA JIKA ADA ---
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Data Tersimpan di Perangkat:",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(bottom = 16.dp),
                            fontWeight = FontWeight.Bold
                        )
                        // Menggunakan Composable 'DataRow' buatan
                        DataRow(label = "Nama", value = profileData.nama)
                        DataRow(label = "Kelas", value = profileData.kelas)
                        DataRow(label = "Hobi", value = profileData.hobi)
                        DataRow(
                            label = "Mode Gelap",
                            // Mengubah Boolean menjadi teks "Ya" atau "Tidak"
                            value = if (profileData.isDarkMode) "Ya" else "Tidak"
                        )
                    }
                }
            } else {
                // --- TAMPILKAN PESAN JIKA DATA KOSONG ---
                Text(
                    text = "Belum ada data, silakan isi profil dulu",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 32.dp)
                )
            }

            // Tombol Kembali
            Button(
                onClick = {
                    navController.navigate("profileForm") {
                        // Hapus semua tumpukan navigasi sebelumnya
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Kembali ke Form")
            }
        }
    }
}

/**
 * Composable BANTUAN untuk menampilkan baris data di Screen 3
 */
@Composable
private fun DataRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(0.4f) // Lebar label 40%
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(0.6f) // Lebar nilai 60%
        )
    }
}