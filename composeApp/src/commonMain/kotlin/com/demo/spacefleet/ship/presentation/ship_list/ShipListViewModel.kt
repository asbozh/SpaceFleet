package com.demo.spacefleet.ship.presentation.ship_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.spacefleet.ship.domain.ShipRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ShipListViewModel(
    private val shipRepository: ShipRepository
) : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(ShipListState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                observeSpaceFleet()
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = ShipListState()
        )

    fun onAction(action: ShipListAction) {
        when (action) {
            is ShipListAction.OnShipClicked -> { /* it should be bubbled up to the root and handled by the navigation */ }
            else -> throw IllegalStateException("Unknown action: $action")
        }
    }

    private fun observeSpaceFleet() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            val result = shipRepository.getAllShips()
            if (result.isSuccess) {
                _state.update {
                    it.copy(
                        ships = result.getOrDefault(emptyList()),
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
}