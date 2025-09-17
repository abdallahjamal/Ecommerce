package com.abood.ecommerce.presentation.viewmodel.ecommerce.review

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.review.Review
import com.abood.ecommerce.domain.network.ConnectivityObserver
import com.abood.ecommerce.domain.usecase.EcommerceUseCase
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.ecommerce.presentation.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val ecommerceUseCase: EcommerceUseCase,
    connectivityObserver: ConnectivityObserver,
    app: Application
) : BaseViewModel(connectivityObserver, app) {

    data class ReviewUiState(
        val reviewsState: UiState<List<Review>> = UiState.Loading,
        val addReviewState: UiState<Unit> = UiState.Loading
    )

    private val _uiState = MutableStateFlow(ReviewUiState())
    val uiState: StateFlow<ReviewUiState> = _uiState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow: SharedFlow<UiEvent> = _eventFlow.asSharedFlow()

    init {
        viewModelScope.launch {
            isConnected.collect { connected ->
                if (!connected) setNoInternetError()
            }
        }
    }

    fun getReviews(productSlug: String) {
        viewModelScope.launch {
            if (!hasInternetConnection()) {
                setNoInternetError()
                return@launch
            }

            _uiState.update { it.copy(reviewsState = UiState.Loading) }

            runCatching { ecommerceUseCase.getReviewsUseCase(productSlug) }.fold(
                onSuccess = { result: Result<List<Review>> ->
                    result.fold(
                        onSuccess = { reviews ->
                            _uiState.update { it.copy(reviewsState = UiState.Success(reviews)) }
                        },
                        onFailure = { throwable ->
                            _uiState.update { it.copy(reviewsState = UiState.Error(throwable)) }
                            _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                        }
                    )
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(reviewsState = UiState.Error(throwable)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                }
            )
        }
    }

    fun addReview(productSlug: String, rating: Int, comment: String) {
        viewModelScope.launch {
            if (!hasInternetConnection()) {
                setNoInternetError()
                return@launch
            }

            _uiState.update { it.copy(addReviewState = UiState.Loading) }

            runCatching { ecommerceUseCase.addReviewUseCase(productSlug, rating, comment) }.fold(
                onSuccess = {
                    _uiState.update { it.copy(addReviewState = UiState.Success(Unit)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar("تمت إضافة التقييم بنجاح"))
                    getReviews(productSlug) // تحديث قائمة التقييمات
                },
                onFailure = { throwable ->
                    _uiState.update { it.copy(addReviewState = UiState.Error(throwable)) }
                    _eventFlow.emit(UiEvent.ShowSnackbar(throwable.message ?: "حدث خطأ"))
                }
            )
        }
    }

    private fun setNoInternetError() {
        _uiState.update {
            it.copy(
                reviewsState = UiState.Error(Exception("No Internet Connection")),
                addReviewState = UiState.Error(Exception("No Internet Connection"))
            )
        }
    }
}
