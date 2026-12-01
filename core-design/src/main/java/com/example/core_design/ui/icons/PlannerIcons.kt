package com.example.core_design.ui.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.ui.graphics.vector.ImageVector
import com.google.api.Monitoring

/**
 * Единый набор иконок.
 *
 * Используется в компонентах и на экранах приложения,
 * чтобы поддерживать единый визуальный стиль.
 */
object PlannerIcons {

    // Actions
    val Add: ImageVector = Icons.Default.Add
    val Edit: ImageVector = Icons.Default.Edit
    val Delete: ImageVector = Icons.Default.Delete
    val Check: ImageVector = Icons.Default.Check

    // Navigation
    val Today: ImageVector = Icons.Default.Home
    val Plan: ImageVector = Icons.Default.CalendarToday
    val GoalsNav: ImageVector = Icons.Default.TrackChanges
    val Trackers: ImageVector = Icons.Default.Insights
    val SectionsNav: ImageVector = Icons.Default.Dashboard

    // General icons
    val Home: ImageVector = Icons.Default.Home
    val Sections: ImageVector = Icons.AutoMirrored.Filled.List

    val Tasks: ImageVector = Icons.Default.Check
    val Calendar: ImageVector = Icons.Default.CalendarToday
    val Events: ImageVector = Icons.Default.Event
    val Habits: ImageVector = Icons.Default.Star
    val Goals: ImageVector = Icons.Default.Flag
    val Finance: ImageVector = Icons.Default.AccountBalanceWallet
    val Notes: ImageVector = Icons.AutoMirrored.Filled.Notes
    val Schedule: ImageVector = Icons.Default.Schedule

    val ChevronLeft: ImageVector = Icons.Default.ChevronLeft
    val ChevronRight: ImageVector = Icons.Default.ChevronRight
}
