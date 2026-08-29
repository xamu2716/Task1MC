package com.example.task1mc.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task1mc.network.getProducts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductListViewModel : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    init {
        viewModelScope.launch {
            _products.value = getProducts()
        }
    }
}