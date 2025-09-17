package com.abood.ecommerce

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.usecase.AppUseCase
import com.abood.ecommerce.presentation.navigation.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(
    private val appUseCase: AppUseCase,
) : ViewModel() {


    private val _startDestination = MutableStateFlow<String?>(null)
    val startDestination: StateFlow<String?> = _startDestination


    init {
        getStartDestination()
    }

    private fun getStartDestination1() {
        viewModelScope.launch {
            appUseCase.readAppEntry().collect { hasSeenOnBoarding ->
                if (hasSeenOnBoarding) {
                    _startDestination.value = Route.AppAuthNavigation.route
                } else {
                    _startDestination.value = Route.AppOnBoardingNavigation.route
                }
            }
        }
    }

    private fun getStartDestination() {
        viewModelScope.launch {
            appUseCase.readAppEntry().collect { hasSeenOnBoarding ->
                if (hasSeenOnBoarding) {
                    appUseCase.readAppLoginUseCase().collect { isLoggedIn ->
                        _startDestination.value = if (isLoggedIn) {
                            Route.AppStartNavigation.route  // روح على الـ Home
                        } else {
                            Route.AppAuthNavigation.route   // روح على الـ Login
                        }
                    }
                } else {
                    // أول مرة → روح على OnBoarding
                    _startDestination.value = Route.AppOnBoardingNavigation.route
                }
            }
        }
    }
}