package com.example.core_design.ui.locale

import androidx.compose.runtime.staticCompositionLocalOf
import java.util.Locale

/**
 * Локаль приложения, доступная во всех Composable-функциях.
 * Значение по умолчанию — локаль системы.
 */
val LocalAppLocale = staticCompositionLocalOf<Locale> {
    Locale.getDefault()
}
