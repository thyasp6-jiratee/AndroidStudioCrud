package my.lspmi.usk

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import my.lspmi.usk.ui.components.AppTextField
import my.lspmi.usk.ui.components.CardShape
import my.lspmi.usk.ui.components.FieldShape
import my.lspmi.usk.ui.components.PasswordTextField
import my.lspmi.usk.ui.components.StatusBanner

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    val context = LocalContext.current
    val dbHelper = remember { DatabaseHelper.getInstance(context) }

    var username by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    val cleanUsername = username.trim()
    val cleanName = name.trim()
    val cleanPhone = phone.trim()

    val isUsernameValid = cleanUsername.matches(USERNAME_REGEX)
    val isPhoneValid = cleanPhone.matches(PHONE_REGEX)
    val passwordsMatch = password == confirmPassword
    val isFormValid = cleanName.isNotBlank() &&
        isUsernameValid &&
        isPhoneValid &&
        password.isNotBlank() &&
        confirmPassword.isNotBlank() &&
        passwordsMatch

    val navigateBackToLogin = {
        navController.navigate(Screen.Login.route) {
            popUpTo(Screen.Login.route) { inclusive = true }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = FieldShape,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
            ) {
                IconButton(onClick = navigateBackToLogin) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Kembali ke Login",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Column(modifier = Modifier.padding(start = 14.dp)) {
                Text(
                    text = "Buat Akun Baru",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Lengkapi data identitas dan keamanan akun.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = CardShape,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)),
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Informasi Pribadi",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                AppTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        errorMessage = ""
                    },
                    label = "Nama Lengkap",
                    leadingIcon = Icons.Rounded.Face,
                    imeAction = ImeAction.Next
                )

                AppTextField(
                    value = username,
                    onValueChange = {
                        username = it
                        errorMessage = ""
                    },
                    label = "Username",
                    leadingIcon = Icons.Rounded.AccountCircle,
                    imeAction = ImeAction.Next,
                    isError = username.isNotBlank() && !isUsernameValid,
                    supportingMessage = if (username.isNotBlank() && !isUsernameValid) {
                        "Username harus 3-15 karakter huruf kecil, angka, _ atau -"
                    } else {
                        null
                    }
                )

                AppTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        errorMessage = ""
                    },
                    label = "Nomor Telepon",
                    leadingIcon = Icons.Rounded.Phone,
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Next,
                    isError = phone.isNotBlank() && !isPhoneValid,
                    supportingMessage = if (phone.isNotBlank() && !isPhoneValid) {
                        "Nomor telepon tidak valid"
                    } else {
                        null
                    }
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                )

                Text(
                    text = "Keamanan Akun",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                PasswordTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        errorMessage = ""
                    },
                    label = "Password",
                    imeAction = ImeAction.Next
                )

                PasswordTextField(
                    value = confirmPassword,
                    onValueChange = {
                        confirmPassword = it
                        errorMessage = ""
                    },
                    label = "Konfirmasi Password",
                    imeAction = ImeAction.Done,
                    isError = confirmPassword.isNotBlank() && !passwordsMatch,
                    supportingMessage = if (confirmPassword.isNotBlank() && !passwordsMatch) {
                        "Password tidak sama"
                    } else {
                        null
                    }
                )

                if (errorMessage.isNotEmpty()) {
                    StatusBanner(message = errorMessage, isSuccess = false)
                }

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = {
                        if (isFormValid) {
                            if (dbHelper.isUsernameTaken(cleanUsername)) {
                                errorMessage = "Username '$cleanUsername' sudah digunakan."
                            } else {
                                val newUser = User(
                                    username = cleanUsername,
                                    name = cleanName,
                                    password = password,
                                    phone = cleanPhone
                                )
                                val success = dbHelper.registerUser(newUser)
                                if (success) {
                                    navigateBackToLogin()
                                } else {
                                    errorMessage = "Registrasi gagal. Silakan periksa kembali data Anda."
                                }
                            }
                        }
                    },
                    enabled = isFormValid,
                    shape = FieldShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text(
                        text = "Daftar Sekarang",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sudah memiliki akun?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextButton(onClick = navigateBackToLogin) {
                Text("Masuk", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}