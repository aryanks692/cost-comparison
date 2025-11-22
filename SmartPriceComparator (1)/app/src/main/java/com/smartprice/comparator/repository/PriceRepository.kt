package com.smartprice.comparator.repository

import com.smartprice.comparator.models.ProductPrice

class PriceRepository {
    
    fun searchProduct(productName: String): List<ProductPrice> {
        return getMockProductPrices(productName)
    }
    
    private fun getMockProductPrices(productName: String): List<ProductPrice> {
        val mockData = mapOf(
            "laptop" to listOf(
                ProductPrice(
                    productName = "Dell Inspiron 15 Laptop",
                    websiteName = "Amazon",
                    price = 45999.0,
                    imageUrl = "https://via.placeholder.com/150/0066cc/FFFFFF?text=Laptop",
                    websiteUrl = "https://amazon.in"
                ),
                ProductPrice(
                    productName = "Dell Inspiron 15 Laptop",
                    websiteName = "Flipkart",
                    price = 43999.0,
                    imageUrl = "https://via.placeholder.com/150/ff9900/FFFFFF?text=Laptop",
                    websiteUrl = "https://flipkart.com"
                ),
                ProductPrice(
                    productName = "Dell Inspiron 15 Laptop",
                    websiteName = "Snapdeal",
                    price = 44499.0,
                    imageUrl = "https://via.placeholder.com/150/e31e24/FFFFFF?text=Laptop",
                    websiteUrl = "https://snapdeal.com"
                )
            ),
            "phone" to listOf(
                ProductPrice(
                    productName = "Samsung Galaxy S23",
                    websiteName = "Amazon",
                    price = 74999.0,
                    imageUrl = "https://via.placeholder.com/150/0066cc/FFFFFF?text=Phone",
                    websiteUrl = "https://amazon.in"
                ),
                ProductPrice(
                    productName = "Samsung Galaxy S23",
                    websiteName = "Flipkart",
                    price = 72999.0,
                    imageUrl = "https://via.placeholder.com/150/ff9900/FFFFFF?text=Phone",
                    websiteUrl = "https://flipkart.com"
                ),
                ProductPrice(
                    productName = "Samsung Galaxy S23",
                    websiteName = "Snapdeal",
                    price = 76499.0,
                    imageUrl = "https://via.placeholder.com/150/e31e24/FFFFFF?text=Phone",
                    websiteUrl = "https://snapdeal.com"
                )
            ),
            "headphones" to listOf(
                ProductPrice(
                    productName = "Sony WH-1000XM5 Wireless Headphones",
                    websiteName = "Amazon",
                    price = 29990.0,
                    imageUrl = "https://via.placeholder.com/150/0066cc/FFFFFF?text=Headphones",
                    websiteUrl = "https://amazon.in"
                ),
                ProductPrice(
                    productName = "Sony WH-1000XM5 Wireless Headphones",
                    websiteName = "Flipkart",
                    price = 28999.0,
                    imageUrl = "https://via.placeholder.com/150/ff9900/FFFFFF?text=Headphones",
                    websiteUrl = "https://flipkart.com"
                ),
                ProductPrice(
                    productName = "Sony WH-1000XM5 Wireless Headphones",
                    websiteName = "Snapdeal",
                    price = 30499.0,
                    imageUrl = "https://via.placeholder.com/150/e31e24/FFFFFF?text=Headphones",
                    websiteUrl = "https://snapdeal.com"
                )
            ),
            "watch" to listOf(
                ProductPrice(
                    productName = "Apple Watch Series 9",
                    websiteName = "Amazon",
                    price = 41900.0,
                    imageUrl = "https://via.placeholder.com/150/0066cc/FFFFFF?text=Watch",
                    websiteUrl = "https://amazon.in"
                ),
                ProductPrice(
                    productName = "Apple Watch Series 9",
                    websiteName = "Flipkart",
                    price = 40999.0,
                    imageUrl = "https://via.placeholder.com/150/ff9900/FFFFFF?text=Watch",
                    websiteUrl = "https://flipkart.com"
                ),
                ProductPrice(
                    productName = "Apple Watch Series 9",
                    websiteName = "Snapdeal",
                    price = 42499.0,
                    imageUrl = "https://via.placeholder.com/150/e31e24/FFFFFF?text=Watch",
                    websiteUrl = "https://snapdeal.com"
                )
            ),
            "tv" to listOf(
                ProductPrice(
                    productName = "Samsung 55-inch 4K Smart TV",
                    websiteName = "Amazon",
                    price = 54999.0,
                    imageUrl = "https://via.placeholder.com/150/0066cc/FFFFFF?text=TV",
                    websiteUrl = "https://amazon.in"
                ),
                ProductPrice(
                    productName = "Samsung 55-inch 4K Smart TV",
                    websiteName = "Flipkart",
                    price = 52999.0,
                    imageUrl = "https://via.placeholder.com/150/ff9900/FFFFFF?text=TV",
                    websiteUrl = "https://flipkart.com"
                ),
                ProductPrice(
                    productName = "Samsung 55-inch 4K Smart TV",
                    websiteName = "Snapdeal",
                    price = 55999.0,
                    imageUrl = "https://via.placeholder.com/150/e31e24/FFFFFF?text=TV",
                    websiteUrl = "https://snapdeal.com"
                )
            )
        )
        
        val query = productName.lowercase().trim()
        
        for ((key, prices) in mockData) {
            if (query.contains(key) || key.contains(query)) {
                return prices
            }
        }
        
        return listOf(
            ProductPrice(
                productName = productName,
                websiteName = "Amazon",
                price = 9999.0,
                imageUrl = "https://via.placeholder.com/150/0066cc/FFFFFF?text=Product",
                websiteUrl = "https://amazon.in"
            ),
            ProductPrice(
                productName = productName,
                websiteName = "Flipkart",
                price = 9499.0,
                imageUrl = "https://via.placeholder.com/150/ff9900/FFFFFF?text=Product",
                websiteUrl = "https://flipkart.com"
            ),
            ProductPrice(
                productName = productName,
                websiteName = "Snapdeal",
                price = 9799.0,
                imageUrl = "https://via.placeholder.com/150/e31e24/FFFFFF?text=Product",
                websiteUrl = "https://snapdeal.com"
            )
        )
    }
}
