package com.example.polskakuchniatradycyjna.vievmodel

import androidx.lifecycle.ViewModel
import com.example.polskakuchniatradycyjna.model.Order
import com.example.polskakuchniatradycyjna.model.PersonOrder

class OrderViewModel : ViewModel() {

    var PersonOrder = PersonOrder()
    var order = Order()

    fun setDish(name: String, price: Double) {
        PersonOrder = PersonOrder.copy(ReadyDishName = name, ReadyDishPrice = price)
    }

    fun confirmPersonOrder() {
        order.personOrders.add(PersonOrder)
    }


}
