package com.example.myapplication3

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CatalogViewModel : ViewModel() {
    private val _products = MutableStateFlow(
        listOf(
            Product(1, "Смартфон", 15000),
            Product(2, "Ноутбук", 35000),
            Product(3, "Навушники", 2500),
            Product(4, "Годинник", 5000),
            Product(5, "Планшет", 12000)
        )
    )
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    fun toggleFavorite(productId: Int) {
        _products.update { list ->
            list.map {
                if (it.id == productId) it.copy(isFavorite = !it.isFavorite) else it
            }
        }
    }

    fun addToCart(productId: Int) {
        _products.update { list ->
            list.map {
                if (it.id == productId) it.copy(isInCart = true) else it
            }
        }
    }

    fun removeFromCart(productId: Int) {
        _products.update { list ->
            list.map {
                if (it.id == productId) it.copy(isInCart = false) else it
            }
        }
    }
}
