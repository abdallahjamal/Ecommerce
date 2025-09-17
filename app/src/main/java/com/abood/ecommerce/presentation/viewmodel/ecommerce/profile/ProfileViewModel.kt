package com.abood.ecommerce.presentation.viewmodel.ecommerce.profile

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abood.ecommerce.data.remote.dto.auth.profile.ProfileUpdateRequestDto
import com.abood.ecommerce.domain.model.AuthResult
import com.abood.ecommerce.domain.model.User

import com.abood.ecommerce.domain.usecase.AppUseCase
import com.abood.ecommerce.domain.usecase.AuthUseCase
import com.abood.ecommerce.presentation.common.UiState

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val appUseCase: AppUseCase,
    private val authUseCase: AuthUseCase
) : ViewModel() {

    private val _profileUiState = MutableStateFlow<UiState<User>>(UiState.Loading)
    val profileUiState: StateFlow<UiState<User>> = _profileUiState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    private val _isSavingProfile = MutableStateFlow(false)
    val isSavingProfile: StateFlow<Boolean> = _isSavingProfile.asStateFlow()

    private val _isLoggingOut = MutableStateFlow(false)
    val isLoggingOut: StateFlow<Boolean> = _isLoggingOut.asStateFlow()

    var isEditing by mutableStateOf(false)
        private set

    // بيانات التعديل
    var editableUsername by mutableStateOf("")
        private set
    var editablePhoneNumber by mutableStateOf("")
        private set
    var editableFirstName by mutableStateOf("")
        private set
    var editableLastName by mutableStateOf("")
        private set
    var editableImageUrl by mutableStateOf("")
        private set

    private var _displayData: User? = null
    private var selectedImageUri: Uri? = null

    init {
        loadUserProfile()
    }

    // ======================= قراءة بيانات المستخدم =======================
    private fun loadUserProfile() {
        viewModelScope.launch {
            _profileUiState.value = UiState.Loading
            appUseCase.readAppUserUseCase().collectLatest { userData ->
                if (userData != null) {
                    _profileUiState.value = UiState.Success(userData)
                    _displayData = userData
                    setEditableFields(userData)
                } else {
                    _profileUiState.value = UiState.Error(Exception("User data not found"))
                }
            }
        }
    }

    private fun setEditableFields(user: User) {
        editableUsername = user.username
        editablePhoneNumber = user.phoneNumber
        editableFirstName = user.firstName
        editableLastName = user.lastName
        editableImageUrl = user.profilePic ?: ""
    }

    // ======================= تحديث القيم النصية =======================
    fun onUsernameChange(newUsername: String) { editableUsername = newUsername }
    fun onPhoneNumberChange(newPhone: String) { editablePhoneNumber = newPhone }
    fun onFirstNameChange(newName: String) { editableFirstName = newName }
    fun onLastNameChange(newName: String) { editableLastName = newName }

    fun setImageUri(uri: Uri) {
        selectedImageUri = uri
        editableImageUrl = uri.toString()
    }

    fun toggleEditMode() {
        isEditing = !isEditing
        if (!isEditing) {
            _displayData?.let { setEditableFields(it) }
            selectedImageUri = null
        }
    }

    // ======================= حفظ التغييرات النصية =======================
    fun saveTextProfile() {
        viewModelScope.launch {
            _isSavingProfile.value = true
            _actionMessage.value = "جارٍ حفظ التغييرات..."
            _profileUiState.value = UiState.Loading

            val updateRequest = ProfileUpdateRequestDto(
                username = editableUsername.takeIf { it != _displayData?.username },
                phone_number = editablePhoneNumber.takeIf { it != _displayData?.phoneNumber },
                first_name = editableFirstName.takeIf { it != _displayData?.firstName },
                last_name = editableLastName.takeIf { it != _displayData?.lastName }
            )

            if (updateRequest.username == null &&
                updateRequest.phone_number == null &&
                updateRequest.first_name == null &&
                updateRequest.last_name == null
            ) {
                _isSavingProfile.value = false
                _actionMessage.value = "لا توجد تغييرات للحفظ."
                return@launch
            }

            try {
                val result = authUseCase.updateProfileUseCase(updateRequest)
                handleResult(result)
            } catch (e: Exception) {
                _isSavingProfile.value = false
                _actionMessage.value = "حدث خطأ أثناء الحفظ."
            }
        }
    }

    // ======================= رفع الصورة وحفظ التغييرات =======================
    fun uploadAndSaveProfileImage(context: Context) {
        val uri = selectedImageUri
        if (uri == null) {
            saveTextProfile()
            return
        }

        _isSavingProfile.value = true
        _actionMessage.value = "جارٍ رفع الصورة..."

        val file = getFileFromUri(context, uri)
        if (file == null || !file.exists()) {
            viewModelScope.launch {
                _actionMessage.emit("فشل في قراءة الصورة، حاول مرة أخرى")
                _isSavingProfile.emit(false)
            }
            return
        }

        viewModelScope.launch {
            try {
                val result = authUseCase.uploadProfilePictureUseCase(file)
                handleResult(result)
            } catch (e: Exception) {
                _isSavingProfile.value = false
                _actionMessage.value = "فشل في رفع الصورة."
            }
        }
    }

    // ======================= معالجة نتائج العمليات =======================
    private suspend fun handleResult(result: AuthResult<User>) {
        when (result) {
            is AuthResult.Loading -> _isSavingProfile.value = true
            is AuthResult.Success -> {
                appUseCase.saveAppUserUseCase(result.data)
                _profileUiState.value = UiState.Success(result.data)
                _displayData = result.data
                _isSavingProfile.value = false
                isEditing = false
                _actionMessage.value = "تم حفظ الملف الشخصي بنجاح!"
                selectedImageUri = null
            }
            is AuthResult.Error -> {
                _isSavingProfile.value = false
                _actionMessage.value = result.message
                Log.d("TAG ERROR", result.message)
            }
        }
    }

    // ======================= تسجيل الخروج =======================
    fun logoutUser() {
        viewModelScope.launch {
            _actionMessage.value = "جاري تسجيل الخروج..."
            _isLoggingOut.value = true

            appUseCase.saveAppUserUseCase(User("","","","","",""))
            appUseCase.saveAppLoginUseCase(false)
            _isLoggingOut.value = false
            _actionMessage.value = null
        }
    }

    fun clearActionMessage() {
        _actionMessage.value = null
    }

    // ======================= تحويل Uri إلى File =======================
    private fun getFileFromUri(context: Context, uri: Uri): File? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return null
            val file = File(context.cacheDir, "temp_image_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(file)
            inputStream.copyTo(outputStream)
            outputStream.close()
            inputStream.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}

