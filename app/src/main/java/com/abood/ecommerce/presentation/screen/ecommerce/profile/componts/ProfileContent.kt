package com.abood.ecommerce.presentation.screen.ecommerce.profile.componts


import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

import com.abood.ecommerce.presentation.viewmodel.ecommerce.profile.ProfileViewModel
import com.abood.ecommerce.R
import com.abood.ecommerce.domain.model.User


@Composable
fun ProfileContent(
    userData: User,
    viewModel: ProfileViewModel,
    isEditing: Boolean,
    isSaving: Boolean,
    showMenu: Boolean,
    onShowMenuChange: (Boolean) -> Unit,
    onImagePick: () -> Unit,
    onLogoutClick: () -> Unit,
    context: Context
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // صورة البروفايل
        Box(modifier = Modifier.size(130.dp)) {
            Card(
                modifier = Modifier.fillMaxSize(),
                shape = CircleShape,
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                AsyncImage(
                    model = if (isEditing && viewModel.editableImageUrl.isNotEmpty()) {
                        viewModel.editableImageUrl
                    } else userData.profilePic ?: R.drawable.profile,
                    contentDescription = "Profile Picture",
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(id = R.drawable.profile),
                    error = painterResource(id = R.drawable.profile),
                    modifier = Modifier.fillMaxSize()
                )
            }

            if (isEditing) {
                IconButton(
                    onClick = onImagePick,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(36.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                        .border(2.dp, MaterialTheme.colorScheme.background, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.AddCircle,
                        contentDescription = "Change Profile Image",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🟢 بيانات المستخدم
        ProfileInfoSection(title = "المعلومات الشخصية") {
            ProfileDetailRow(
                icon = { Icon(Icons.Default.Person, contentDescription = null) },
                label = "اسم المستخدم",
                value = viewModel.editableUsername,
                isEditable = isEditing,
                onValueChange = viewModel::onUsernameChange
            )
            ProfileDetailRow(
                icon = { Icon(Icons.Default.Person, contentDescription = null) },
                label = "الاسم الأول",
                value = viewModel.editableFirstName,
                isEditable = isEditing,
                onValueChange = viewModel::onFirstNameChange
            )
            ProfileDetailRow(
                icon = { Icon(Icons.Default.Person, contentDescription = null) },
                label = "الاسم الأخير",
                value = viewModel.editableLastName,
                isEditable = isEditing,
                onValueChange = viewModel::onLastNameChange
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        ProfileInfoSection(title = "معلومات الاتصال") {
            ProfileDetailRow(
                icon = { Icon(Icons.Default.Email, contentDescription = null) },
                label = "البريد الإلكتروني",
                value = userData.email,
                isEditable = false
            )
            ProfileDetailRow(
                icon = { Icon(Icons.Default.Phone, contentDescription = null) },
                label = "رقم الهاتف",
                value = if (isEditing) viewModel.editablePhoneNumber else userData.phoneNumber,
                isEditable = isEditing,
                onValueChange = viewModel::onPhoneNumberChange
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (isEditing) {
            Button(
                onClick = { viewModel.uploadAndSaveProfileImage(context) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                enabled = !isSaving
            ) {
                if (isSaving) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("حفظ التعديلات")
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .padding(top = 12.dp, end = 16.dp)

    ) {
        IconButton(onClick = { onShowMenuChange(true) }) {
            Icon(Icons.Default.MoreVert, contentDescription = "خيارات")
        }

        DropdownMenu(
            expanded = showMenu,
            onDismissRequest = { onShowMenuChange(false) }
        ) {
            if (isEditing) {
                DropdownMenuItem(
                    text = { Text("حفظ") },
                    onClick = {
                        onShowMenuChange(false)
                        viewModel.uploadAndSaveProfileImage(context)
                    }
                )
                DropdownMenuItem(
                    text = { Text("إلغاء") },
                    onClick = {
                        onShowMenuChange(false)
                        viewModel.toggleEditMode()
                    }
                )
            } else {
                DropdownMenuItem(
                    text = { Text("تعديل") },
                    onClick = {
                        onShowMenuChange(false)
                        viewModel.toggleEditMode()
                    }
                )
                DropdownMenuItem(
                    text = { Text("خروج") },
                    onClick = {
                        onShowMenuChange(false)
                        viewModel.logoutUser()
                        onLogoutClick()
                    }
                )
            }
        }
    }
}
