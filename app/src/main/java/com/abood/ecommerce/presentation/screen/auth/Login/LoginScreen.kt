package com.abood.ecommerce.presentation.screen.auth.Login

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.gestures.detectTapGestures

import androidx.compose.material.icons.filled.AccountCircle

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState

import androidx.compose.runtime.collectAsState
import androidx.compose.ui.input.pointer.pointerInput

import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.navigation.compose.hiltViewModel
import com.abood.e_commerce.presentation.screens.auth.components.InputPasswordField
import com.abood.e_commerce.presentation.screens.auth.components.InputTextField
import com.abood.ecommerce.presentation.screen.auth.data.domain.UiEvent
import com.abood.ecommerce.presentation.viewmodel.auth.LoginViewModel
import kotlinx.coroutines.flow.collectLatest


@OptIn(ExperimentalAnimationApi::class)
@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onNavigateToRegister: () -> Unit = {},
    onForgotPassword: () -> Unit = {},
    onSuccessLogin: () -> Unit = {},
    loginViewModel : LoginViewModel = hiltViewModel()
) {

    val uiState by loginViewModel.uiState.collectAsState()

    val keyboardController = LocalSoftwareKeyboardController.current


    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(Unit) {
        loginViewModel.eventFlow.collectLatest { event ->
            when (event) {
                is UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }

                is UiEvent.NavigateToEmailVerification -> TODO()
            }
        }
    }


    val visible = remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible.value = true }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
            .pointerInput(Unit) {
                detectTapGestures { keyboardController?.hide() }
            }
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Logo with animation
            AnimatedVisibility(
                visible = visible.value,
                enter = fadeIn(tween(800)) + scaleIn(tween(800))
            ) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = null,
                    modifier = Modifier
                        .size(100.dp)
                        .padding(bottom = 32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = visible.value,
                enter = slideInVertically(tween(500)) + fadeIn(tween(500))
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Welcome Back",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        InputTextField("Email", uiState.email, {
                            loginViewModel.updateEmail(it)
                        }, Icons.Default.Email, KeyboardType.Email)

                        InputPasswordField(
                            value = uiState.password,
                            onValueChange = {
                                loginViewModel.updatePassword(it)
                            },
                            label = "Password",
                            visible = uiState.isPasswordVisible,
                            onToggleVisibility = { loginViewModel.togglePasswordVisibility() }
                        )



                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            TextButton(onClick = onForgotPassword) {
                                Text("Forgot Password?")
                            }
                        }

                        AnimatedVisibility(
                            visible = true,
                            enter = slideInVertically(tween(300)) + fadeIn(tween(300))
                        ) {
                            Button(
                                onClick = {
                                    keyboardController?.hide()
                                    loginViewModel.login {
                                        onSuccessLogin()
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                shape = RoundedCornerShape(12.dp),
                                enabled = !uiState.isLoading
                            ) {
                                AnimatedContent(
                                    targetState = uiState.isLoading,
                                    transitionSpec = {
                                        fadeIn() with fadeOut()
                                    }) { loading ->
                                    if (loading) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(24.dp),
                                            color = MaterialTheme.colorScheme.surface,
                                            strokeWidth = 2.dp
                                        )
                                    } else {
                                        Text("Login")
                                    }
                                }
                            }
                        }

                        // Centered "Or continue with"
                        Text(
                            text = "Or continue with",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            textAlign = TextAlign.Center
                        )

// Social buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically,

                            ) {
                            SocialLoginButton(
                                icon = Icons.Filled.AccountCircle,
                                onClick = {}
                            )
                            SocialLoginButton(
                                icon = Icons.Filled.Lock,
                                onClick = {}
                            )
                            SocialLoginButton(
                                icon = Icons.Filled.Email,
                                onClick = {}
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Don't have an account?",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Spacer(modifier = Modifier.width(4.dp))

                            // Animated "Sign up" button
                            AnimatedVisibility(
                                visible = true,
                                enter = slideInHorizontally(
                                    initialOffsetX = { it / 2 },
                                    animationSpec = tween(durationMillis = 500, delayMillis = 200)
                                ) + fadeIn(
                                    animationSpec = tween(
                                        durationMillis = 500,
                                        delayMillis = 200
                                    )
                                )
                            ) {
                                TextButton(onClick = onNavigateToRegister) {
                                    Text(
                                        "Sign up",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }


                    }
                }
            }
        }}
    }
}



@Composable
fun SocialLoginButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}






@Preview
@Composable
fun MyDesignBothThemesPreview() {
    MaterialTheme() {
//        LoginScreen()
    }
}