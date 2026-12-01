package com.example.feature_calendar.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.core_design.ui.components.cards.PlannerCard
import com.example.core_design.ui.components.indicators.PlannerBadge
import com.example.core_domain.model.CalendarEvent
import com.example.localization.Strings
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
internal fun EventRow(
    event: CalendarEvent,
    onClick: () -> Unit = {},
    locale: Locale
) {
    PlannerCard(
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = event.title,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyLarge
            )

            if (event.isAllDay) {
                PlannerBadge(text = stringResource(id = Strings.Calendar.ALL_DAY))
            }
        }

        val timeText = if (event.isAllDay) {
            stringResource(id = Strings.Calendar.ALL_DAY)
        } else {
            val crossesMidnight =
                event.startDateTime.toLocalDate() !=
                        event.endDateTime.toLocalDate()

            val formatter = if (crossesMidnight) {
                DateTimeFormatter.ofPattern("d MMM, HH:mm", locale)
            } else {
                DateTimeFormatter.ofPattern("HH:mm", locale)
            }

            val start = event.startDateTime.format(formatter)
            val end = event.endDateTime.format(formatter)
            stringResource(id = Strings.Calendar.TIME_RANGE, start, end)
        }

        Text(
            text = timeText,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )

        event.location
            ?.takeIf { it.isNotBlank() }
            ?.let { location ->
                Text(
                    text = location,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

        if (event.description.isNotBlank()) {
            Text(
                text = event.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}