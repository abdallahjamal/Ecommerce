package com.abood.ecommerce.presentation.screen.ecommerce.profile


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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.abood.ecommerce.presentation.common.UiState
import com.abood.ecommerce.presentation.screen.ecommerce.profile.componts.ProfileDetailRow
import com.abood.ecommerce.presentation.screen.ecommerce.profile.componts.ProfileInfoSection
import com.abood.ecommerce.presentation.viewmodel.ecommerce.profile.ProfileViewModel
import com.abood.ecommerce.R
import com.abood.ecommerce.presentation.common.HandleResultUI
import com.abood.ecommerce.presentation.screen.ecommerce.profile.componts.ProfileContent


@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = hiltViewModel(),
    onLogoutClick: () -> Unit
) {
    val profileUiState by viewModel.profileUiState.collectAsState()
    val actionMessage by viewModel.actionMessage.collectAsState()
    val isSavingProfile by viewModel.isSavingProfile.collectAsState()
    val isEditing = viewModel.isEditing
    var showMenu by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val imagePickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let { viewModel.setImageUri(it) }
        }

    // 🟢 رسائل SnackBar
    LaunchedEffect(actionMessage) {
        actionMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearActionMessage()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            HandleResultUI(
                state = profileUiState,
                loadingContent = {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                },
                errorContent = {
                    Text(
                        text = "خطأ في تحميل البيانات: ${it.message}",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                },
                successContent = { userData ->
                    ProfileContent(
                        userData = userData,
                        viewModel = viewModel,
                        isEditing = isEditing,
                        isSaving = isSavingProfile,
                        showMenu = showMenu,
                        onShowMenuChange = { showMenu = it },
                        onImagePick = { imagePickerLauncher.launch("image/*") },
                        onLogoutClick = onLogoutClick,
                        context = context
                    )
                }
            )
        }
    }
}


@Composable
fun ProfileScreen1(
    viewModel: ProfileViewModel = hiltViewModel(),
    onLogoutClick: () -> Unit
) {
    val profileUiState by viewModel.profileUiState.collectAsState(initial = UiState.Loading)
    val actionMessage by viewModel.actionMessage.collectAsState(initial = null)
    val isSavingProfile by viewModel.isSavingProfile.collectAsState(initial = false)
    val isEditing = viewModel.isEditing
    var showMenu by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val imagePickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let { viewModel.setImageUri(it) }
        }

    LaunchedEffect(actionMessage) {
        actionMessage?.let {
            try {
                snackbarHostState.showSnackbar(it)
            } catch (_: Exception) {}
            viewModel.clearActionMessage()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            when (val state = profileUiState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is UiState.Success -> {
                    val userData = state.data

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // صورة البروفايل
                        Box(modifier = Modifier.size(130.dp)) {
                            Card(
                                modifier = Modifier.fillMaxSize(),
                                shape = CircleShape,
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                val imageModel = if (isEditing && viewModel.editableImageUrl.isNotEmpty()) {
                                    viewModel.editableImageUrl
                                } else userData.profilePic ?: R.drawable.profile

                                AsyncImage(
                                    model = imageModel,
                                    contentDescription = "Profile Picture",
                                    contentScale = ContentScale.Crop,
                                    placeholder = painterResource(id = R.drawable.profile),
                                    error = painterResource(id = R.drawable.profile),
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            if (isEditing) {
                                IconButton(
                                    onClick = { imagePickerLauncher.launch("image/*") },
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

                        Spacer(modifier = Modifier.height(16.dp))

                        if (!isEditing) {
                            Text(
                                text = userData.username ?: "اسم المستخدم",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // معلومات شخصية
                        ProfileInfoSection(title = "المعلومات الشخصية") {
                            if (isEditing) {
                                OutlinedTextField(
                                    value = viewModel.editableUsername,
                                    onValueChange = viewModel::onUsernameChange,
                                    label = { Text("اسم المستخدم") },
                                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = viewModel.editableFirstName,
                                    onValueChange = viewModel::onFirstNameChange,
                                    label = { Text("الاسم الأول") },
                                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = viewModel.editableLastName,
                                    onValueChange = viewModel::onLastNameChange,
                                    label = { Text("الاسم الأخير") },
                                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    singleLine = true
                                )
                            } else {
                                ProfileDetailRow(
                                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    label = "الاسم الأول",
                                    value = userData.firstName,
                                    isEditable = false
                                )
                                ProfileDetailRow(
                                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    label = "الاسم الأخير",
                                    value = userData.lastName ?: "",
                                    isEditable = false
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // معلومات الاتصال
                        ProfileInfoSection(title = "معلومات الاتصال") {
                            ProfileDetailRow(
                                icon = { Icon(Icons.Default.Email, contentDescription = null) },
                                label = "البريد الإلكتروني",
                                value = userData.email ?: "",
                                isEditable = false
                            )
                            ProfileDetailRow(
                                icon = { Icon(Icons.Default.Phone, contentDescription = null) },
                                label = "رقم الهاتف",
                                value = if (isEditing) viewModel.editablePhoneNumber else userData.phoneNumber
                                    ?: "",
                                isEditable = isEditing,
                                onValueChange = viewModel::onPhoneNumberChange
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        if (isEditing) {
                            Button(
                                onClick = { viewModel.uploadAndSaveProfileImage(context) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                shape = RoundedCornerShape(16.dp),
                                enabled = !isSavingProfile
                            ) {
                                if (isSavingProfile) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(24.dp),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Text("حفظ التعديلات", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }

                    // ⬅️ القائمة المنسدلة (Dropdown)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 12.dp, end = 16.dp)
                    ) {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "خيارات",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }

                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false },
                            offset = DpOffset(x = 0.dp, y = 0.dp),
                            modifier = Modifier
                                .width(150.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp)
                                )
                        ) {
                            if (isEditing) {
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.Done, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                                    text = { Text("حفظ", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        if (!isSavingProfile) viewModel.uploadAndSaveProfileImage(context)
                                    },
                                    enabled = !isSavingProfile
                                )
                                Divider()
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.Close, contentDescription = null, tint = MaterialTheme.colorScheme.error) },
                                    text = { Text("إلغاء", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.toggleEditMode()
                                    }
                                )
                            } else {
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                                    text = { Text("تعديل", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.toggleEditMode()
                                    }
                                )
                                Divider()
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.ExitToApp, contentDescription = null, tint = MaterialTheme.colorScheme.error) },
                                    text = { Text("خروج", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.logoutUser()
                                        onLogoutClick()
                                    }
                                )
                            }
                        }
                    }
                }

                is UiState.Error -> {
                    Text(
                        text = "خطأ في تحميل البيانات.",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                UiState.Idle -> TODO()
            }
        }
    }
}


@Composable
fun ProfileScreen2(
    viewModel: ProfileViewModel = hiltViewModel(),
    onLogoutClick: () -> Unit
) {
    val profileUiState by viewModel.profileUiState.collectAsState()
    val actionMessage by viewModel.actionMessage.collectAsState()
    val isSavingProfile by viewModel.isSavingProfile.collectAsState()
    val isEditing = viewModel.isEditing
    var showMenu by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val imagePickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let { viewModel.setImageUri(it) }
        }

    LaunchedEffect(actionMessage) {
        actionMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearActionMessage()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            when (val state = profileUiState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is UiState.Success -> {
                    val userData = state.data

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // صورة البروفايل
                        Box(modifier = Modifier.size(130.dp)) {
                            Card(
                                modifier = Modifier.fillMaxSize(),
                                shape = CircleShape,
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                if (isEditing && viewModel.editableImageUrl.isNotEmpty()) {
                                    Image(
                                        painter = rememberAsyncImagePainter(viewModel.editableImageUrl),
                                        contentDescription = "Profile Picture",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    AsyncImage(
                                        model = userData.profilePic ?: R.drawable.profile,
                                        contentDescription = "Profile Picture",
                                        contentScale = ContentScale.Crop,
                                        placeholder = painterResource(id = R.drawable.profile),
                                        error = painterResource(id = R.drawable.profile),
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }

                            if (isEditing) {
                                IconButton(
                                    onClick = { imagePickerLauncher.launch("image/*") },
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

                        Spacer(modifier = Modifier.height(16.dp))

                        if (!isEditing) {
                            Text(
                                text = userData.username ?: "اسم المستخدم",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // معلومات شخصية
                        ProfileInfoSection(title = "المعلومات الشخصية") {
                            if (isEditing) {
                                OutlinedTextField(
                                    value = viewModel.editableUsername,
                                    onValueChange = viewModel::onUsernameChange,
                                    label = { Text("اسم المستخدم") },
                                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = viewModel.editableFirstName,
                                    onValueChange = viewModel::onFirstNameChange,
                                    label = { Text("الاسم الأول") },
                                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = viewModel.editableLastName,
                                    onValueChange = viewModel::onLastNameChange,
                                    label = { Text("الاسم الأخير") },
                                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    singleLine = true
                                )
                            } else {
                                ProfileDetailRow(
                                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    label = "الاسم الأول",
                                    value = userData.firstName,
                                    isEditable = false
                                )
                                ProfileDetailRow(
                                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                                    label = "الاسم الأخير",
                                    value = userData.lastName ?: "",
                                    isEditable = false
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // معلومات الاتصال
                        ProfileInfoSection(title = "معلومات الاتصال") {
                            ProfileDetailRow(
                                icon = { Icon(Icons.Default.Email, contentDescription = null) },
                                label = "البريد الإلكتروني",
                                value = userData.email ?: "",
                                isEditable = false
                            )
                            ProfileDetailRow(
                                icon = { Icon(Icons.Default.Phone, contentDescription = null) },
                                label = "رقم الهاتف",
                                value = if (isEditing) viewModel.editablePhoneNumber else userData.phoneNumber
                                    ?: "",
                                isEditable = isEditing,
                                onValueChange = viewModel::onPhoneNumberChange
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        if (isEditing) {
                            Button(
                                onClick = { viewModel.uploadAndSaveProfileImage(context) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                shape = RoundedCornerShape(16.dp),
                                enabled = !isSavingProfile
                            ) {
                                if (isSavingProfile) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(24.dp),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Text("حفظ التعديلات", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }

                    // ⬅️ القائمة المنسدلة (Dropdown) مربوطة بزر الثلاث نقاط
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 12.dp, end = 16.dp)
                    ) {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "خيارات",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }

                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false },
                            offset = DpOffset(x = 0.dp, y = 0.dp), // يظهر تحت الزر مباشرة
                            modifier = Modifier
                                .width(150.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp)
                                )
                        ) {
                            if (isEditing) {
                                DropdownMenuItem(
                                    leadingIcon = {
                                        Icon(Icons.Default.Done, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    },
                                    text = { Text("حفظ", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.uploadAndSaveProfileImage(context)
                                    }
                                )
                                Divider()
                                DropdownMenuItem(
                                    leadingIcon = {
                                        Icon(Icons.Default.Close, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                                    },
                                    text = { Text("إلغاء", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.toggleEditMode()
                                    }
                                )
                            } else {
                                DropdownMenuItem(
                                    leadingIcon = {
                                        Icon(Icons.Default.Edit, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    },
                                    text = { Text("تعديل", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.toggleEditMode()
                                    }
                                )
                                Divider()
                                DropdownMenuItem(
                                    leadingIcon = {
                                        Icon(Icons.Default.ExitToApp, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                                    },
                                    text = { Text("خروج", fontSize = 14.sp) },
                                    onClick = {
                                        showMenu = false
                                        viewModel.logoutUser()
                                        onLogoutClick()
                                    }
                                )
                            }
                        }
                    }
                }

                is UiState.Error -> {
                    Text(text = "خطأ في تحميل البيانات.", color = MaterialTheme.colorScheme.error)
                }

                UiState.Idle -> TODO()
            }
        }
    }
}






@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    MaterialTheme {
        ProfileScreen(){}
    }
}