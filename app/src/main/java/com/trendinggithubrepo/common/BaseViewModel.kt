package com.trendinggithubrepo.common

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.updateAndGet

abstract class BaseViewModel<STATE : UIState, EVENT : UIEvent>(initialSTATE: STATE) : ViewModel() {
    private val _state = MutableStateFlow<STATE>(initialSTATE)
    val state = _state.asStateFlow()

    val currentState: STATE
        get() = state.value

    private val _event = MutableSharedFlow<EVENT?>()
    val event = _event.asSharedFlow()

    protected fun sendEvent(uiEvent: EVENT) {
        _event.tryEmit(uiEvent)
    }

    protected fun updateState(update: (old: STATE) -> STATE): STATE = _state.updateAndGet(update)
}