package com.demo.spacefleet.ship.presentation.ship_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.spacefleet.ship.domain.ShipRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ShipDetailsViewModel(
    private val shipRepository: ShipRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ShipDetailsState())
    val state = _state
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = ShipDetailsState()
        )

    fun loadShip(shipId: String) {
        if (_state.value.ship?.id == shipId) return
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            val result = shipRepository.getShipById(shipId)
            if (result.isSuccess) {
                _state.update {
                    it.copy(
                        ship = result.getOrDefault(null),
                        isLoading = false
                    )
                }
            } else {
                _state.update {
                    it.copy(
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onAction(action: ShipDetailsAction) {
        when (action) {
            ShipDetailsAction.OnGoBackClicked -> {
                // do nothing the action is bubbled up to the NavigationRoot
            }
            ShipDetailsAction.OnShowMapClicked -> {
                _state.update { it.copy(isMapVisible = true) }
            }
            else -> throw IllegalArgumentException("Unknown action: $action")
        }
    }

}