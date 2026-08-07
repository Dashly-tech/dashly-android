package com.alizadeturkan.dashly.domain

data class CartItem(
    val id:Int,
    val menuItemId:Int,
    val name:String,
    val price:Double,
    val image:String?,
    val quantity:Int,
    val subtotal:Double
)

