package com.yourdomain.tractorrentalapp.navigation // Adjust package name

sealed class Screen(val route: String) {
    object Splash : Screen("splash_screen")
    object Login : Screen("login_screen")
    object Otp : Screen("otp_screen/{verificationId}") { // Pass verificationId
        fun createRoute(verificationId: String) = "otp_screen/$verificationId"
    }
    object ProfileSetup : Screen("profile_setup_screen")

    // Renter Screens
    object RenterHome : Screen("renter_home_screen")
    object TractorDetails : Screen("tractor_details_screen/{tractorId}") {
        fun createRoute(tractorId: String) = "tractor_details_screen/$tractorId"
    }
    object CreateBooking : Screen("create_booking_screen/{tractorId}") {
        fun createRoute(tractorId: String) = "create_booking_screen/$tractorId"
    }
    object MyBookingsRenter : Screen("my_bookings_renter_screen")


    // Owner Screens
    object OwnerDashboard : Screen("owner_dashboard_screen")
    object AddEditTractor : Screen("add_edit_tractor_screen?tractorId={tractorId}") { // Optional tractorId for edit
        fun createRoute(tractorId: String? = null) =
            if (tractorId != null) "add_edit_tractor_screen?tractorId=$tractorId"
            else "add_edit_tractor_screen"
    }
    object MyTractorsOwner : Screen("my_tractors_owner_screen")
    object ManageBookingsOwner : Screen("manage_bookings_owner_screen")

    // Common
    object Profile : Screen("profile_screen")
    object ChatList : Screen("chat_list_screen") // For later
    object Chat : Screen("chat_screen/{chatId}/{recipientName}") { // For later
        fun createRoute(chatId: String, recipientName: String) = "chat_screen/$chatId/$recipientName"
    }

    // Add other screens as you define them
}
    