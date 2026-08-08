package com.alizadeturkan.dashly.domain.model

data class CartItemUiModel(
    val id:Int,
    val menuItemId:Int,
    val name:String,
    val price:Double,
    val image:String?,
    val quantity:Int,
    val subtotal:Double
)