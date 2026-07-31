package com.alizadeturkan.dashly.core.navigation

import kotlinx.serialization.Serializable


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
    data object AllRestaurants : Screen

//    @Serializable
//    data class DishDetail(val dishId: String) : Screen
}