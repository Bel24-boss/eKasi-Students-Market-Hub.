package com.example.ekasistudentsmarkethub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ekasistudentsmarkethub.domain.model.Accommodation
import com.example.ekasistudentsmarkethub.domain.repository.AccommodationRepository
import com.example.ekasistudentsmarkethub.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class AccommodationViewModel @Inject constructor(
    private val repository: AccommodationRepository
) : ViewModel() {

    private val _accommodationsState = MutableStateFlow<Resource<List<Accommodation>>>(Resource.Loading())
    val accommodationsState: StateFlow<Resource<List<Accommodation>>> = _accommodationsState

    init {
        getAccommodations()
    }

    fun getAccommodations() {
        repository.getAccommodations().onEach { result ->
            _accommodationsState.value = result
        }.launchIn(viewModelScope)
    }
}
