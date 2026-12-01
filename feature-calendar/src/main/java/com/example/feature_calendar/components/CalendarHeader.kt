package com.example.feature_calendar.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.core_design.ui.components.buttons.PlannerButton
import com.example.core_design.ui.components.buttons.PlannerButtonStyle
import com.example.core_design.ui.components.buttons.PlannerIconButton
import com.example.core_design.ui.components.common.PlannerSectionHeader
import com.example.core_design.ui.icons.PlannerIcons
import com.example.feature_calendar.CalendarViewMode
import com.example.localization.Strings
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
internal fun CalendarHeader(
    selectedDate: LocalDate,
    viewMode: CalendarViewMode,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onToday: () -> Unit,
    locale: Locale
) {
    val title = when (viewMode) {
        CalendarViewMode.MONTH,
        CalendarViewMode.WEEK -> selectedDate.format(
            DateTimeFormatter.ofPattern("LLLL yyyy", locale)
        ).replaceFirstChar { it.uppercase(locale) }

        CalendarViewMode.DAY -> selectedDate.format(
            DateTimeFormatter.ofPattern("d MMMM yyyy", locale)
        )
    }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PlannerSectionHeader(title = stringResource(id = Strings.Calendar.TITLE))

            PlannerButton(
                text = stringResource(id = Strings.Calendar.TODAY),
                onClick = onToday,
                style = PlannerButtonStyle.TEXT
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PlannerIconButton(
                icon = PlannerIcons.ChevronLeft,
                contentDescription = stringResource(id = Strings.Calendar.PREV_PERIOD),
                onClick = onPrevious
            )

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            PlannerIconButton(
                icon = PlannerIcons.ChevronRight,
                contentDescription = stringResource(id = Strings.Calendar.NEXT_PERIOD),
                onClick = onNext
            )
        }
    }
}
