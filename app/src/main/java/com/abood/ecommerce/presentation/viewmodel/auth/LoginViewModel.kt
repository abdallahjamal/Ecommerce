package com.abood.ecommerce.presentation.viewmodel.auth

import android.app.Application
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.abood.e_commerce.presentation.screens.auth.data.domain.LoginUiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.e_commerce.presentation.screens.auth.data.domain.ValidationResult
import com.abood.ecommerce.data.remote.dto.auth.login.LoginRequestDto
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.usecase.AppUseCase
import com.abood.ecommerce.domain.usecase.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authUseCase: AuthUseCase,
    private val appUseCase: AppUseCase,
    private val context: Application,
) : AndroidViewModel(context) {


    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow: SharedFlow<UiEvent> = _eventFlow.asSharedFlow()


    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
        Log.d("TAG ViewModel", _uiState.value.email)
    }

    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
        Log.d("TAG ViewModel", _uiState.value.password)
    }

    fun togglePasswordVisibility() {
        _uiState.value = _uiState.value.copy(
            isPasswordVisible = !_uiState.value.isPasswordVisible
        )
    }

    fun login(onSuccess: () -> Unit) {
        val validationResult = validateFields()
        if (!validationResult.isValid) {
            viewModelScope.launch {
                _eventFlow.emit(UiEvent.ShowSnackbar(validationResult.errorMessage ?: "Unknown error"))
            }
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val loginRequest = LoginRequestDto(
                email = _uiState.value.email,
                password = _uiState.value.password
            )

            when (val result = authUseCase.loginUseCase(loginRequest)) {
                is AuthResult.Success -> {
                    val tokenData = result.data.access
                    appUseCase.saveAppLoginUseCase(true)
                    appUseCase.saveAuthTokenUseCase(tokenData)

                    when (val profileResult = authUseCase.getProfileUseCase(tokenData)) {
                        is AuthResult.Success -> {
                            appUseCase.saveAppUserUseCase(profileResult.data)
                            _uiState.value = _uiState.value.copy(isLoading = false)
                            _eventFlow.emit(UiEvent.ShowSnackbar("تم تسجيل الدخول بنجاح!"))
                            onSuccess()
                        }
                        is AuthResult.Error -> {
                            _uiState.value = _uiState.value.copy(isLoading = false)
                            _eventFlow.emit(UiEvent.ShowSnackbar(profileResult.message))
                        }
                        else -> Unit
                    }
                }
                is AuthResult.Error -> {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                    _eventFlow.emit(UiEvent.ShowSnackbar(result.message))
                }
                is AuthResult.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }



    private fun validateFields(): ValidationResult {
        val fields = _uiState.value

        return when {
            fields.email.isBlank() && fields.password.isBlank() ->
                ValidationResult(false, "Please enter email and password")

            fields.email.isBlank() ->
                ValidationResult(false, "Please enter your email")

            !Patterns.EMAIL_ADDRESS.matcher(fields.email).matches() ->
                ValidationResult(false, "Invalid email format")

            fields.password.isBlank() ->
                ValidationResult(false, "Please enter your password")

            else -> ValidationResult(true, null)
        }
    }




//    if (!hasInternetConnection()) {
//            viewModelScope.launch {
//                _eventFlow.emit(UiEvent.ShowSnackbar("No internet connection"))
//            }
//            return
//        }
//    private fun hasInternetConnection(): Boolean {
//        return NetworkUtils.isNetworkAvailable(context)
//    }


//    fun readAndPrintToken() {
//        viewModelScope.launch {
//            // ⬅️ طلب قراءة التوكن من UseCase وجمع (collect) قيمته
//            useCase.readAuthTokenUseCase().collectLatest { token ->
//                if (token != null) {
//                    Log.d("AUTH_TOKEN", "The saved token is: $token")
//                } else {
//                    Log.d("AUTH_TOKEN", "No token found.")
//                }
//            }
//        }
//    }
//
//    fun printUserData() {
//        viewModelScope.launch {
//            useCase.readAuthUserUseCase().collectLatest { userData ->
//                if (userData != null) {
//                    Log.d("USER_DATA", "User's email: ${userData.email}")
//                    Log.d("USER_DATA", "User's username: ${userData.username}")
//                } else {
//                    Log.d("USER_DATA", "No user data found.")
//                }
//            }
//        }
//    }

}


