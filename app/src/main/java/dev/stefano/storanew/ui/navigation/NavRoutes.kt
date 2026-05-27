package dev.stefano.storanew.ui.navigation

object NavRoutes {
    const val CHECKOUT = "checkout"
    const val CREATE_ITEM = "create_item"
    const val LOGIN = "login"
    const val SIGN_IN = "signin"
    const val SIGN_UP = "signup"
    const val PASSWORD = "password/{email}"
    const val DEVICE_SETTINGS = "device_settings"

    fun passwordRoute(email: String) = "password/$email"
}
