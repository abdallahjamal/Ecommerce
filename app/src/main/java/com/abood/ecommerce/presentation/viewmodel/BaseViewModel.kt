package com.abood.ecommerce.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.network.ConnectivityObserver
import com.abood.ecommerce.utils.NetworkUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel(
    private val connectivityObserver: ConnectivityObserver,
    private val app: Application
) : AndroidViewModel(app) {

    private val _isConnected = MutableStateFlow(NetworkUtils.isNetworkAvailable(app))
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()

    init {
        observeNetwork()
    }

    private fun observeNetwork() {
        viewModelScope.launch {
            connectivityObserver.observe().collect { status ->
                when (status) {
                    ConnectivityObserver.Status.Available -> _isConnected.value = true
                    else -> _isConnected.value = false
                }
            }
        }
    }

    protected fun hasInternetConnection(): Boolean {
        return _isConnected.value && NetworkUtils.isNetworkAvailable(app)
    }
}
