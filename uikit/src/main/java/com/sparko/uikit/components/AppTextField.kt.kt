package com.sparko.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.sparko.uikit.theme.AppTheme
import com.sparko.uikit.icons.CloseEye
import com.sparko.uikit.icons.OpenEye

@Composable
fun AppTextField (
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    errorText: String? = null,
    isPassword: Boolean = false,
    visible: Boolean = false,
    onToggleVisible: (()-> Unit)? = null,
) {
    val borderColor = if (errorText != null) Color.Red else AppTheme.colors.stroke

    Column(modifier = Modifier) {
        Box {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                visualTransformation = if (isPassword && !visible) {
                    PasswordVisualTransformation()
                } else {
                    VisualTransformation.None
                },
                modifier = modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                    .background(AppTheme.colors.primaryLight.copy(alpha = 0.3f))
                    .padding(horizontal = 16.dp),
                textStyle = AppTheme.typography.title3Medium.copy(color = AppTheme.colors.dark),
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (value.isEmpty()) {
                            BasicText(
                                text = label,
                                style = AppTheme.typography.title3Medium.copy(
                                    color = AppTheme.colors.placeholder
                                    )
                                )
                        }
                        innerTextField()
                    }
                }
            )
            if (isPassword && onToggleVisible != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 16.dp)
                        .clickable(onClick = onToggleVisible)
                ) {
                    Icon(
                        imageVector = if (visible) CloseEye else OpenEye,
                        contentDescription = if (visible) "Hide password" else "Show password",
                        tint = AppTheme.colors.dark,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
        if (errorText != null) {
            Spacer(modifier = Modifier.height(4.dp))
            BasicText(
                text = errorText,
                style = AppTheme.typography.title3Medium.copy(color = Color.Red)
            )
        }
    }
}
