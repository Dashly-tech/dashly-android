package com.alizadeturkan.dashly.core.navigation

import kotlinx.serialization.Serializable


@Serializable
sealed interface Screen {

    @Serializable
    data object Welcome : Screen

    @Serializable
    data object Login : Screen

    @Serializable
    data object Register : Screen

    @Serializable
    data object AllApp : Screen

    @Serializable
    data object DishesCatalog : Screen

    @Serializable
    data object AllRestaurants : Screen{
    }

    @Serializable
    data class Menu(val restaurantId: String) : Screen
    @Serializable
    data object Cart : Screen
    @Serializable
    data object Profile : Screen

}