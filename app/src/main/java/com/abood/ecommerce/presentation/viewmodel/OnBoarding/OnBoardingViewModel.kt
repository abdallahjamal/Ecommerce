package com.abood.ecommerce.presentation.viewmodel.OnBoarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.usecase.AppUseCase
import com.abood.ecommerce.presentation.screen.OnBoarding.OnBoardingEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnBoardingViewModel @Inject constructor(
    private val appUseCase: AppUseCase
) : ViewModel(){


    fun onEvent(event: OnBoardingEvent, onSuccess: () -> Unit) {
        when (event) {
            is OnBoardingEvent.SaveAppEntry -> {
                saveAppEntry(onSuccess)
            }
        }
    }


    private fun saveAppEntry(onSuccess: () -> Unit) {
        viewModelScope.launch {
            appUseCase.saveAppEntry()
            onSuccess()
        }
    }
}