package com.example.personal_life_planner

import android.os.Bundle
import android.text.format.DateFormat
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_design.ui.icons.PlannerIcons
import com.example.core_design.ui.locale.LocalAppLocale
import com.example.core_design.ui.locale.LocalTimeFormat
import com.example.core_design.ui.locale.TimeFormat
import com.example.core_design.ui.theme.LightSage
import com.example.core_design.ui.theme.PersonalLifePlannerTheme
import com.example.core_design.ui.theme.Spacing
import com.example.feature_calendar.CalendarScreen
import com.example.feature_home.HomeScreen
import com.example.localization.Strings
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val configuration = LocalConfiguration.current
            val appLocale = configuration.locales[0]
            val timeFormat =
                if (DateFormat.is24HourFormat(this)) TimeFormat.HOUR_24
                else TimeFormat.HOUR_12

            CompositionLocalProvider(
                LocalAppLocale provides appLocale,
                LocalTimeFormat provides timeFormat
            ) {
                PersonalLifePlannerTheme {
                    PlannerApp()
                }
            }
        }
    }
}

@Composable
fun PlannerApp() {
    var selectedTab by remember {
        mutableIntStateOf(0)
    }

    val tabs = listOf(
        Strings.Nav.TODAY,
        Strings.Nav.PLAN,
        Strings.Nav.GOALS,
        Strings.Nav.TRACKERS,
        Strings.Nav.SECTIONS
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            PlannerBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->

        when (selectedTab) {
            0 -> HomeScreen(
                modifier = Modifier.padding(innerPadding)
            )

            1 -> CalendarScreen(
                modifier = Modifier.padding(innerPadding)
            )

            else -> PlaceholderScreen(
                titleRes = tabs[selectedTab],
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun PlannerBottomBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val items = listOf(
        Triple(PlannerIcons.Today, Strings.Nav.TODAY, 0),
        Triple(PlannerIcons.Plan, Strings.Nav.PLAN, 1),
        Triple(PlannerIcons.GoalsNav, Strings.Nav.GOALS, 2),
        Triple(PlannerIcons.Trackers, Strings.Nav.TRACKERS, 3),
        Triple(PlannerIcons.SectionsNav, Strings.Nav.SECTIONS, 4)
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp
    ) {
        items.forEach { (icon, labelRes, index) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = {
                    onTabSelected(index)
                },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = stringResource(labelRes)
                    )
                },
                label = {
                    Text(
                        text = stringResource(labelRes),
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = LightSage,
                    unselectedIconColor =
                        MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor =
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun PlaceholderScreen(
    @StringRes titleRes: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = stringResource(titleRes),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = stringResource(Strings.Placeholder.COMING_SOON),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
