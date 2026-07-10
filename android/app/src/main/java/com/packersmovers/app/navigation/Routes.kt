package com.packersmovers.app.navigation

sealed class Routes(val route: String) {
    object Splash : Routes("splash")
    object Login : Routes("login")
    object Register : Routes("register")

    // Customer graph
    object CustomerHome : Routes("customer_home")
    object NewBooking : Routes("new_booking")
    object BookingDetail : Routes("booking_detail/{bookingId}") {
        fun build(bookingId: String) = "booking_detail/$bookingId"
    }
    object CustomerNotifications : Routes("customer_notifications")
    object CustomerProfile : Routes("customer_profile")

    // Mover graph
    object MoverHome : Routes("mover_home")
    object MoverJobDetail : Routes("mover_job_detail/{bookingId}") {
        fun build(bookingId: String) = "mover_job_detail/$bookingId"
    }
    object MoverProfile : Routes("mover_profile")
}
