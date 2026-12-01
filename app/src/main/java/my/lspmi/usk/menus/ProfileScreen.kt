package my.lspmi.usk.menus

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.unit.sp
import my.lspmi.usk.DatabaseHelper
import my.lspmi.usk.PHONE_REGEX
import my.lspmi.usk.User
import my.lspmi.usk.ui.components.AppTextField
import my.lspmi.usk.ui.components.CardShape
import my.lspmi.usk.ui.components.FieldShape
import my.lspmi.usk.ui.components.StatusBanner
import my.lspmi.usk.ui.components.UserAvatar

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    user: User?,
    onUserUpdated: () -> Unit,
    onUserDeleted: () -> Unit = {}
) {
    val context = LocalContext.current
    val dbHelper = remember { DatabaseHelper.getInstance(context) }

    var name by remember(user) { mutableStateOf(user?.name ?: "") }
    var phone by remember(user) { mutableStateOf(user?.phone ?: "") }

    var message by remember { mutableStateOf("") }
    var isSuccess by remember { mutableStateOf(false) }

    var showDeleteDialog by remember { mutableStateOf(false) }

    val cleanName = name.trim()
    val cleanPhone = phone.trim()
    val isPhoneValid = cleanPhone.matches(PHONE_REGEX)
    val canSave = cleanName.isNotBlank() && isPhoneValid

    val scrollState = rememberScrollState()
    var editMode by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .imePadding()
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ===== Header Card =====
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = CardShape,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserAvatar(
                    name = user?.name,
                    size = 82.dp,
                    fontSize = 28.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = user?.name?.ifBlank { "Pengguna" } ?: "Pengguna",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "@${user?.username ?: ""}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        if (message.isNotEmpty()) {
            StatusBanner(message = message, isSuccess = isSuccess)
        }

        // ===== Form Card =====
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = CardShape,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Detail Informasi",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (editMode) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    ) {
                        Text(
                            text = if (editMode) "Mode Edit" else "Tersimpan",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (editMode) {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                AppTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        message = ""
                    },
                    label = "Nama Lengkap",
                    leadingIcon = Icons.Rounded.Person,
                    imeAction = ImeAction.Next,
                    readOnly = !editMode
                )

                AppTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        message = ""
                    },
                    label = "Nomor Telepon",
                    leadingIcon = Icons.Rounded.Phone,
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Done,
                    isError = phone.isNotBlank() && !isPhoneValid,
                    supportingMessage = if (phone.isNotBlank() && !isPhoneValid) {
                        "Nomor telepon tidak valid"
                    } else {
                        null
                    },
                    readOnly = !editMode
                )

                Spacer(modifier = Modifier.height(2.dp))

                if (editMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                name = user?.name ?: ""
                                phone = user?.phone ?: ""
                                message = ""
                                editMode = false
                            },
                            shape = FieldShape,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Batal", fontWeight = FontWeight.SemiBold)
                        }

                        Button(
                            onClick = {
                                if (canSave && user != null) {
                                    val updated = dbHelper.updateUser(
                                        username = user.username,
                                        newName = cleanName,
                                        newPhone = cleanPhone
                                    )
                                    if (updated) {
                                        message = "Profil telah diperbarui"
                                        isSuccess = true
                                        onUserUpdated()
                                        editMode = false
                                    } else {
                                        message = "Gagal memperbarui profil"
                                        isSuccess = false
                                    }
                                }
                            },
                            enabled = canSave,
                            shape = FieldShape,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Simpan", fontWeight = FontWeight.SemiBold)
                        }
                    }
                } else {
                    Button(
                        onClick = {
                            message = ""
                            editMode = true
                        },
                        shape = FieldShape,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Edit Profil",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    // Tombol Hapus Profil
                    OutlinedButton(
                        onClick = {
                            message = ""
                            showDeleteDialog = true
                        },
                        shape = FieldShape,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Hapus Profil",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }

    // ===== Dialog Konfirmasi Hapus =====
    if (showDeleteDialog && user != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Delete,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = { Text("Hapus Profil?") },
            text = {
                Text(
                    "Akun @${user.username} akan dihapus permanen. " +
                            "Anda akan otomatis logout dan tidak bisa login lagi " +
                            "dengan akun ini."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false

                        // 1. Hapus user dari DB → login dengan username ini akan gagal
                        val deleted = try {
                            dbHelper.writableDatabase.delete(
                                "users",                 // sesuaikan nama tabel bila beda
                                "username = ?",
                                arrayOf(user.username)
                            ) > 0
                        } catch (e: Exception) {
                            false
                        }

                        if (deleted) {
                            // 2. Bersihkan session (SharedPreferences umum)
                            clearSessionPrefs(context)

                            // 3. Kabari parent (kalau di-wire)
                            onUserDeleted()

                            // 4. Paksa restart total ke halaman login
                            forceRestartToLogin(context)
                        } else {
                            message = "Gagal menghapus profil"
                            isSuccess = false
                        }
                    }
                ) {
                    Text(
                        "Hapus",
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Batal") }
            }
        )
    }
}

/** Hapus session di prefs umum supaya user benar-benar "keluar". */
private fun clearSessionPrefs(context: Context) {
    val commonNames = listOf(
        "session", "session_prefs", "user_session",
        "auth", "auth_prefs", "login", "login_prefs",
        "user", "user_prefs",
        "my.lspmi.usk", "my.lspmi.usk_preferences"
    )
    commonNames.forEach { name ->
        try {
            context.getSharedPreferences(name, Context.MODE_PRIVATE).edit().clear().apply()
        } catch (_: Exception) { /* abaikan */ }
    }
}

/**
 * Restart total activity utama: hapus semua activity di task,
 * lalu buka ulang dari awal → app re-check status login → ke Login screen.
 */
private fun forceRestartToLogin(context: Context) {
    val activity = context.findActivity() ?: return
    try {
        val intent = Intent(activity, activity.javaClass).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        activity.startActivity(intent)
        activity.finishAffinity()
    } catch (_: Exception) {
        activity.recreate()
    }
}

/** Unwrap ContextWrapper → Activity untuk recreate()/restart. */
private fun Context.findActivity(): Activity? {
    var ctx: Context = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}