package ua.kpi.practical_example_5

sealed class Screen(val route: String) {
    sealed class BasicScreen(route: String) : Screen(route) {
        object MainScreen : BasicScreen("basic_main_menu")
        object GasForecast : BasicScreen("basic_gas_forecast")
        object UserInfo : BasicScreen("basic_user_info")
    }
    sealed class MediumScreen(route: String) : Screen(route) {
        object MainScreen : MediumScreen("medium_main_menu")
        object GasForecast : MediumScreen("medium_gas_forecast")
        object UserInfo : MediumScreen("medium_user_info")
        object GasDetails : MediumScreen("medium_gas_details")
    }
    sealed class AdvancedScreen(route: String) : Screen(route) {
        object MainScreen : AdvancedScreen("advanced_main_menu")
        object GasForecast : AdvancedScreen("advanced_gas_forecast")
        object UserInfo : AdvancedScreen("advanced_user_info")
        object GasDetails : AdvancedScreen("advanced_gas_details")
    }
}