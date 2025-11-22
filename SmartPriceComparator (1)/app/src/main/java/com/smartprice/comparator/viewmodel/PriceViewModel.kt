package com.smartprice.comparator.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.smartprice.comparator.models.ProductPrice
import com.smartprice.comparator.repository.PriceRepository

class PriceViewModel : ViewModel() {
    
    private val repository = PriceRepository()
    
    private val _productPrices = MutableLiveData<List<ProductPrice>>()
    val productPrices: LiveData<List<ProductPrice>> = _productPrices
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage
    
    fun searchProduct(productName: String) {
        if (productName.isBlank()) {
            _errorMessage.value = "Please enter a product name"
            return
        }
        
        _isLoading.value = true
        _errorMessage.value = ""
        
        try {
            val prices = repository.searchProduct(productName)
            
            if (prices.isNotEmpty()) {
                val minPrice = prices.minByOrNull { it.price }?.price ?: 0.0
                
                val updatedPrices = prices.map { productPrice ->
                    productPrice.copy(isLowestPrice = productPrice.price == minPrice)
                }
                
                _productPrices.value = updatedPrices
            } else {
                _errorMessage.value = "No products found"
                _productPrices.value = emptyList()
            }
        } catch (e: Exception) {
            _errorMessage.value = "Error fetching prices: ${e.message}"
            _productPrices.value = emptyList()
        } finally {
            _isLoading.value = false
        }
    }
    
    fun refresh(productName: String) {
        searchProduct(productName)
    }
}
