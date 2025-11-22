package com.smartprice.comparator.models

data class ProductPrice(
    val productName: String,
    val websiteName: String,
    val price: Double,
    val imageUrl: String,
    val websiteUrl: String,
    var isLowestPrice: Boolean = false
)
