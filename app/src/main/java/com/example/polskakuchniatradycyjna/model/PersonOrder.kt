package com.example.polskakuchniatradycyjna.model

data class PersonOrder(
    val customDish: String? = null ,
    val customDishPrice: Double = 0.0 ,
    val ReadyDishName: String? = null ,
    val ReadyDishPrice: Double = 0.0 ,
) {
    val totalPrice: Double
        get() = customDishPrice + ReadyDishPrice
}
