package com.example.ekasistudentsmarkethub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ekasistudentsmarkethub.domain.model.Product
import com.example.ekasistudentsmarkethub.domain.repository.MarketplaceRepository
import com.example.ekasistudentsmarkethub.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarketplaceViewModel @Inject constructor(
    private val repository: MarketplaceRepository
) : ViewModel() {

    private val _productsState = MutableStateFlow<Resource<List<Product>>>(Resource.Loading())
    val productsState: StateFlow<Resource<List<Product>>> = _productsState

    private val _addProductState = MutableStateFlow<Resource<Unit>?>(null)
    val addProductState: StateFlow<Resource<Unit>?> = _addProductState

    init {
        getProducts()
    }

    fun getProducts() {
        repository.getProducts().onEach { result ->
            _productsState.value = result
        }.launchIn(viewModelScope)
    }

    fun addProduct(product: Product) {
        viewModelScope.launch {
            _addProductState.value = Resource.Loading()
            val result = repository.addProduct(product)
            _addProductState.value = result
            if (result is Resource.Success) {
                getProducts() // Refresh list
            }
        }
    }

    fun resetAddProductState() {
        _addProductState.value = null
    }
}
