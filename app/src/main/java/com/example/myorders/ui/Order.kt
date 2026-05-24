package com.example.myorders.ui

data class Order(
    val title: String,
    val subtitle: String,
    val pickup: String,
    val drop: String,
    val price: String,
    val cancelled: Boolean
)
