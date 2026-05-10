package com.example.adaftifapp.ui.navigation

// Navigation Routes
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object RoleSelection : Screen("role_selection")

    // Teacher routes
    object TeacherDashboard : Screen("teacher_dashboard")
    object CreateMateri : Screen("create_materi")
    object EditMateri : Screen("edit_materi/{idMateri}") {
        fun createRoute(idMateri: String) = "edit_materi/$idMateri"
    }
    object CreateSoal : Screen("create_soal")
    object EditSoal : Screen("edit_soal/{idSoal}") {
        fun createRoute(idSoal: String) = "edit_soal/$idSoal"
    }
    object StudentManagement : Screen("student_management")
    object StudentProgress : Screen("student_progress/{uidSiswa}") {
        fun createRoute(uidSiswa: String) = "student_progress/$uidSiswa"
    }
    object Analytics : Screen("analytics")
    object TeacherProfile : Screen("teacher_profile")

    // Student routes
    object StudentDashboard : Screen("student_dashboard")
    object MateriList : Screen("materi_list")
    object MateriDetail : Screen("materi_detail/{idMateri}") {
        fun createRoute(idMateri: String) = "materi_detail/$idMateri"
    }
    object QuizList : Screen("quiz_list")
    object QuizStart : Screen("quiz_start/{kategori}") {
        fun createRoute(kategori: String) = "quiz_start/$kategori"
    }
    object QuizQuestion : Screen("quiz_question/{kategori}") {
        fun createRoute(kategori: String) = "quiz_question/$kategori"
    }
    object QuizResult : Screen("quiz_result/{idHasil}") {
        fun createRoute(idHasil: String) = "quiz_result/$idHasil"
    }
    object StudentProgressDetail : Screen("student_progress_detail")
    object StudentProfile : Screen("student_profile")

    // Shared routes
    object Settings : Screen("settings")
    object Profile : Screen("profile")
}

// Navigation Arguments
object NavArgs {
    const val ARG_ID_MATERI = "idMateri"
    const val ARG_ID_SOAL = "idSoal"
    const val ARG_UID_SISWA = "uidSiswa"
    const val ARG_KATEGORI = "kategori"
    const val ARG_ID_HASIL = "idHasil"
}

