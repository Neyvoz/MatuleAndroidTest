package com.sparko.matule

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.sparko.matule.domain.Project
import com.sparko.uikit.components.AppButton
import com.sparko.uikit.components.AppSelect
import com.sparko.uikit.components.AppTextField
import com.sparko.uikit.theme.AppTheme

@Composable
fun ProjectCreateScreen(onConfirm: (Project) -> Unit) {
    var type by remember { mutableStateOf<String?>(null) }
    var name by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var assignee by remember { mutableStateOf<String?>(null) }
    var source by remember { mutableStateOf("") }
    var category by remember { mutableStateOf<String?>(null) }
    var photoUri by remember { mutableStateOf<String?>(null) }
    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> photoUri = uri?.toString() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(24.dp))
        BasicText(
            text = "Создать проект",
            style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(24.dp))

        AppSelect(
            label = "Выберите тип",
            selected = type,
            options = listOf("Тип 1", "Тип 2"),
            onSelect = { type = it },
        )
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = name, onValueChange = { name = it }, label = "Введите имя")
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = startDate, onValueChange = { startDate = it }, label = "дд.мм.гггг")
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = endDate, onValueChange = { endDate = it }, label = "дд.мм.гггг")
        Spacer(modifier = Modifier.height(16.dp))
        AppSelect(
            label = "Выберите кому",
            selected = assignee,
            options = listOf("Пользователь 1", "Пользователь 2"),
            onSelect = { assignee = it },
        )
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = source, onValueChange = { source = it }, label = "example.com")
        Spacer(modifier = Modifier.height(16.dp))
        AppSelect(
            label = "Выберите категорию",
            selected = category,
            options = listOf("Категория 1", "Категория 2"),
            onSelect = { category = it },
        )
        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(AppTheme.colors.primaryLight.copy(alpha = 0.2f))
                .clickable{
                    photoPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
            contentAlignment = Alignment.Center,
        ) {
            if (photoUri != null) {
                AsyncImage(model = photoUri, contentDescription = null, modifier = Modifier.fillMaxSize())
            } else {
                BasicText(
                    text = "+",
                    style = AppTheme.typography.title1ExtraBold.copy(color = AppTheme.colors.dark.copy(alpha = 0.4f))
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        AppButton(
            text = "Подтвердить",
            enabled = name.isNotEmpty() && type != null && assignee != null && category != null && photoUri != null,
            onClick = {
                onConfirm(
                    Project(
                        id = System.currentTimeMillis(),
                        name = name,
                        type = type!!,
                        startDate = startDate,
                        endDate = endDate,
                        assignee = assignee!!,
                        source = source,
                        category = category!!,
                        email = source,
                        photoUri = photoUri!!,
                    )
                )
            },
        )
    }
}