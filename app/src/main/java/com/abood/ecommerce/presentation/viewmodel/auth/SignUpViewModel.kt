package com.abood.ecommerce.presentation.viewmodel.auth

import android.app.Application
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.abood.e_commerce.presentation.screens.auth.data.domain.SignUpUiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.e_commerce.presentation.screens.auth.data.domain.ValidationResult
import com.abood.ecommerce.data.remote.dto.auth.signup.RegisterRequestDto
import com.abood.ecommerce.domain.model.AuthResult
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
class SignUpViewModel @Inject constructor(
    private val authUseCase: AuthUseCase,
    private val context: Application
) : AndroidViewModel(context) {



    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow: SharedFlow<UiEvent> = _eventFlow.asSharedFlow()


    fun updateUserName(username: String) {
        _uiState.value = _uiState.value.copy(username = username)
    }

    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }

    fun updatePhone(phone: String) {
        _uiState.value = _uiState.value.copy(phone = phone)
    }

    fun togglePasswordVisibility() {
        _uiState.value = _uiState.value.copy(
            isPasswordVisible = !_uiState.value.isPasswordVisible
        )
    }

    fun signUp() {
        val validationResult = validateFields()


        if (!validationResult.isValid) {
            viewModelScope.launch {
                _eventFlow.emit(UiEvent.ShowSnackbar(validationResult.errorMessage ?: "Invalid input"))
            }
            return
        }


        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(isLoading = true)

            val username = _uiState.value.username
            val email = _uiState.value.email
            val password = _uiState.value.password
            val phoneNumber = _uiState.value.phone


            val registerRequest = RegisterRequestDto(
                username = username,
                phone_number = phoneNumber,
                first_name = "$username,first",
                last_name = "$username,last",
                email = email,
                password = password,
                re_password = password
            )


            Log.d("REGISTER_DATA", registerRequest.toString())


            authUseCase.registerUseCase(
                registerRequest
            ).let { result ->

                _uiState.value = _uiState.value.copy(isLoading = false)

                when (result) {
                    is AuthResult.Loading -> {

                    }

                    is AuthResult.Success -> {
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        Log.d("REGISTER_FLOW", "Register request result: $result")
                        _eventFlow.emit(UiEvent.ShowSnackbar("Registration successful"))
                        _eventFlow.emit(UiEvent.NavigateToEmailVerification(email))
                    }

                    is AuthResult.Error -> {
                        _uiState.value = _uiState.value.copy(isLoading = false)
                            Log.e("REGISTER_ERROR", result.message)
                        _eventFlow.emit(UiEvent.ShowSnackbar(result.message))
                    }
                }
            }
        }
    }


    private fun validateFields(): ValidationResult {
        val fields = _uiState.value

        return when {
            fields.email.isBlank() && fields.password.isBlank() && fields.phone.isBlank() && fields.username.isBlank() ->
                ValidationResult(false, "Please enter All The Fields")
            fields.email.isBlank() ->
                ValidationResult(false, "Please enter your email")
            !Patterns.EMAIL_ADDRESS.matcher(fields.email).matches() ->
                ValidationResult(false, "Invalid email format")
            fields.password.isBlank() ->
                ValidationResult(false, "Please enter your password")
            fields.password.length < 6 ->
                ValidationResult(false, "Password must be at least 6 characters")
            fields.phone.isBlank() ->
                ValidationResult(false, "Please enter your phone")
            fields.phone.length < 10 ->
                ValidationResult(false, "Phone must be at least 10 digits")
            fields.username.isBlank() ->
                ValidationResult(false, "Please enter your username")
            else -> ValidationResult(true, null)
        }
    }



//        if (!hasInternetConnection()) {
//            viewModelScope.launch {
//                _eventFlow.emit(UiEvent.ShowSnackbar("No internet connection"))
//            }
//            return
//        }
//    private fun hasInternetConnection(): Boolean {
//        return NetworkUtils.isNetworkAvailable(context)
//    }
}
