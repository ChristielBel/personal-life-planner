package com.example.core_design.ui.components.inputs

import android.text.format.DateFormat
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.core_design.ui.components.buttons.PlannerIconButton
import com.example.core_design.ui.locale.LocalAppLocale
import com.example.core_design.ui.locale.LocalTimeFormat
import com.example.core_design.ui.locale.TimeFormat
import com.example.localization.Strings
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlannerTimePickerField(
    value: String,
    onTimeSelected: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    val locale = LocalAppLocale.current
    val timeFormat = LocalTimeFormat.current
    val is24Hour = timeFormat == TimeFormat.HOUR_24

    val timePattern = DateFormat.getBestDateTimePattern(
        locale,
        if (is24Hour) "Hm" else "hm"
    )

    val displayTimeFormatter = DateTimeFormatter.ofPattern(
        timePattern,
        locale
    )

    val displayTime = runCatching {
        LocalTime.parse(value).format(displayTimeFormatter)
    }.getOrDefault(value)

    var isPickerVisible by rememberSaveable {
        mutableStateOf(false)
    }

    OutlinedTextField(
        value = displayTime,
        onValueChange = {},
        modifier = modifier.fillMaxWidth(),
        label = {
            Text(label)
        },
        readOnly = true,
        singleLine = true,
        trailingIcon = {
            PlannerIconButton(
                icon = Icons.Outlined.Schedule,
                contentDescription = label,
                onClick = {
                    isPickerVisible = true
                }
            )
        },
    )

    if (isPickerVisible) {
        val initialTime = runCatching {
            LocalTime.parse(value)
        }.getOrDefault(LocalTime.of(9, 0))

        val timePickerState = rememberTimePickerState(
            initialHour = initialTime.hour,
            initialMinute = initialTime.minute,
            is24Hour = is24Hour
        )

        AlertDialog(
            onDismissRequest = {
                isPickerVisible = false
            },
            title = {
                Text(label)
            },
            text = {
                TimePicker(
                    state = timePickerState,
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val selectedTime = LocalTime.of(
                            timePickerState.hour,
                            timePickerState.minute
                        )

                        onTimeSelected(
                            selectedTime.format(
                                DateTimeFormatter.ofPattern("HH:mm")
                            )
                        )

                        isPickerVisible = false
                    }
                ) {
                    Text(stringResource(id = Strings.Common.SAVE))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        isPickerVisible = false
                    }
                ) {
                    Text(stringResource(id = Strings.Common.CANCEL))
                }
            }
        )
    }
}
