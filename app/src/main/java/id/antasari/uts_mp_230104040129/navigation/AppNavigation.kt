package id.antasari.uts_mp_230104040129.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import id.antasari.uts_mp_230104040129.screens.ProfileFormScreen
import id.antasari.uts_mp_230104040129.screens.ProfileSummaryScreen
import id.antasari.uts_mp_230104040129.screens.SavedSettingsScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    // Ini adalah parameter yang kita angkat dari MainActivity
    isDarkMode: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = "profileForm"
    ) {
        // Screen 1: Form Profil
        composable(route = "profileForm") {
            ProfileFormScreen(navController = navController)
        }

        // Screen 2: Ringkasan Profil
        composable(
            // Ini adalah rute DENGAN argumen
            route = "profileSummary/{nama}/{kelas}/{hobi}",
            arguments = listOf(
                navArgument("nama") { type = NavType.StringType },
                navArgument("kelas") { type = NavType.StringType },
                navArgument("hobi") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Parsing argumen HARUS di dalam lambda composable
            val nama = backStackEntry.arguments?.getString("nama") ?: "Data Hilang"
            val kelas = backStackEntry.arguments?.getString("kelas") ?: "Data Hilang"
            val hobi = backStackEntry.arguments?.getString("hobi") ?: "Data Hilang"

            // Panggil Screen 2 dan teruskan semua datanya
            ProfileSummaryScreen(
                nama = nama,
                kelas = kelas,
                hobi = hobi,
                navController = navController,
                // Teruskan state mode gelap & fungsi pengubahnya
                isDarkMode = isDarkMode,
                onThemeChange = onThemeChange
            )
        }

        // Screen 3: Pengaturan Tersimpan
        composable(route = "savedSettings") {
            SavedSettingsScreen(navController = navController)
        }
    }
}