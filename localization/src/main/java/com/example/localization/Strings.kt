package com.example.localization

import androidx.annotation.StringRes

object Strings {

    object Common {
        @StringRes
        val SAVE = R.string.action_save
        @StringRes
        val CANCEL = R.string.action_cancel
        @StringRes
        val DELETE = R.string.action_delete
        @StringRes
        val EDIT = R.string.action_edit
        @StringRes
        val ADD = R.string.action_add
        @StringRes
        val ADD_EVENT = R.string.action_add_event
    }

    object Nav {
        @StringRes
        val TODAY = R.string.nav_today
        @StringRes
        val PLAN = R.string.nav_plan
        @StringRes
        val GOALS = R.string.nav_goals
        @StringRes
        val TRACKERS = R.string.nav_trackers
        @StringRes
        val SECTIONS = R.string.nav_sections
    }

    object Placeholder {
        @StringRes
        val COMING_SOON = R.string.placeholder_coming_soon
    }

    object Home {
        @StringRes
        val GREETING = R.string.home_greeting
        @StringRes
        val SUBTITLE = R.string.home_subtitle
        @StringRes
        val THIS_WEEK = R.string.home_this_week
        @StringRes
        val PRIORITIES = R.string.home_priorities
        @StringRes
        val NO_TASKS = R.string.home_no_tasks
        @StringRes
        val MAIN_TODAY = R.string.home_main_today
        @StringRes
        val MAIN_TODAY_SUBTITLE = R.string.home_main_today_subtitle

        @StringRes
        val SCHEDULE = R.string.home_schedule
        @StringRes
        val SCHEDULE_SUBTITLE = R.string.home_schedule_subtitle
        @StringRes
        val NO_EVENTS = R.string.home_no_events

        @StringRes
        val HABITS = R.string.home_habits
        @StringRes
        val HABITS_SUBTITLE = R.string.home_habits_subtitle
        @StringRes
        val HABITS_PROGRESS = R.string.home_habits_progress
        @StringRes
        val NO_HABITS = R.string.home_no_habits

        @StringRes
        val GOALS = R.string.home_goals
        @StringRes
        val GOALS_SUBTITLE = R.string.home_goals_subtitle
        @StringRes
        val NO_ACTIVE_GOAL = R.string.home_no_active_goal
        @StringRes
        val GOAL_PROGRESS = R.string.home_goal_progress
        @StringRes
        val NEXT_STEP = R.string.home_next_step

        @StringRes
        val FINANCES = R.string.home_finances
        @StringRes
        val FINANCES_SUBTITLE = R.string.home_finances_subtitle
        @StringRes
        val BUDGET_BALANCE = R.string.home_budget_balance
        @StringRes
        val BUDGET_NOT_SET = R.string.home_budget_not_set
        @StringRes
        val BUDGET_AMOUNT = R.string.home_budget_amount
        @StringRes
        val CURRENCY_EURO = R.string.home_currency_euro
        @StringRes
        val DEMO_DATA = R.string.home_demo_data

        @StringRes
        val THOUGHT_OF_THE_DAY = R.string.home_thought_of_the_day
        @StringRes
        val THOUGHT_OF_THE_DAY_SUBTITLE = R.string.home_thought_of_the_day_subtitle
        @StringRes
        val NOTE_TITLE = R.string.home_note_title
        @StringRes
        val NOTE_PLACEHOLDER = R.string.home_note_placeholder

        @StringRes
        val QUICK_ADD = R.string.home_quick_add
        @StringRes
        val QUICK_ADD_SUBTITLE = R.string.home_quick_add_subtitle
        @StringRes
        val QUICK_ADD_TASK = R.string.home_quick_add_task
        @StringRes
        val QUICK_ADD_EVENT = R.string.home_quick_add_event
        @StringRes
        val QUICK_ADD_NOTE = R.string.home_quick_add_note
        @StringRes
        val QUICK_ADD_EXPENSE = R.string.home_quick_add_expense

        @StringRes
        val TASKS_PROGRESS = R.string.home_tasks_progress
        @StringRes
        val TASK_COMPLETED = R.string.home_task_completed
    }

    object Task {
        @StringRes
        val NEW = R.string.task_new
        @StringRes
        val EDIT = R.string.task_edit
        @StringRes
        val TITLE = R.string.task_title
        @StringRes
        val DATE = R.string.task_date
        @StringRes
        val DESCRIPTION = R.string.task_description
        @StringRes
        val DELETE_TITLE = R.string.task_delete_title
        @StringRes
        val DELETE_MESSAGE = R.string.task_delete_message
        @StringRes
        val DELETE_CANCEL = R.string.task_delete_cancel
    }

    object Calendar {
        @StringRes
        val TITLE = R.string.calendar_title
        @StringRes
        val TODAY = R.string.calendar_today
        @StringRes
        val PREV_PERIOD = R.string.calendar_prev_period
        @StringRes
        val NEXT_PERIOD = R.string.calendar_next_period
        @StringRes
        val MODE_MONTH = R.string.calendar_mode_month
        @StringRes
        val MODE_WEEK = R.string.calendar_mode_week
        @StringRes
        val MODE_DAY = R.string.calendar_mode_day

        @StringRes
        val WEEKDAY_MON = R.string.calendar_weekday_mon
        @StringRes
        val WEEKDAY_TUE = R.string.calendar_weekday_tue
        @StringRes
        val WEEKDAY_WED = R.string.calendar_weekday_wed
        @StringRes
        val WEEKDAY_THU = R.string.calendar_weekday_thu
        @StringRes
        val WEEKDAY_FRI = R.string.calendar_weekday_fri
        @StringRes
        val WEEKDAY_SAT = R.string.calendar_weekday_sat
        @StringRes
        val WEEKDAY_SUN = R.string.calendar_weekday_sun

        @StringRes
        val ALL_DAY = R.string.calendar_all_day
        @StringRes
        val STARTED_EARLIER = R.string.calendar_started_earlier
        @StringRes
        val TIME_RANGE = R.string.calendar_time_range

        @StringRes
        val EVENTS_TITLE = R.string.calendar_events_title
        @StringRes
        val NO_EVENTS_TITLE = R.string.calendar_no_events_title
        @StringRes
        val NO_EVENTS_DESC = R.string.calendar_no_events_desc

        @StringRes
        val DIALOG_EDIT_TITLE = R.string.calendar_dialog_edit_title
        @StringRes
        val DIALOG_NEW_TITLE = R.string.calendar_dialog_new_title
        @StringRes
        val DIALOG_EDIT_DESC = R.string.calendar_dialog_edit_desc
        @StringRes
        val DIALOG_NEW_DESC = R.string.calendar_dialog_new_desc

        @StringRes
        val FIELD_TITLE = R.string.calendar_field_title
        @StringRes
        val FIELD_TITLE_PLACEHOLDER = R.string.calendar_field_title_placeholder
        @StringRes
        val FIELD_DATE = R.string.calendar_field_date
        @StringRes
        val FIELD_ALL_DAY = R.string.calendar_field_all_day
        @StringRes
        val FIELD_START_TIME = R.string.calendar_field_start_time
        @StringRes
        val FIELD_END_TIME = R.string.calendar_field_end_time
        @StringRes
        val FIELD_LOCATION = R.string.calendar_field_location
        @StringRes
        val FIELD_LOCATION_PLACEHOLDER = R.string.calendar_field_location_placeholder
        @StringRes
        val FIELD_DESCRIPTION = R.string.calendar_field_description
        @StringRes
        val FIELD_DESCRIPTION_PLACEHOLDER = R.string.calendar_field_description_placeholder

        @StringRes
        val TIME_PLACEHOLDER_START = R.string.calendar_time_placeholder_start
        @StringRes
        val TIME_PLACEHOLDER_END = R.string.calendar_time_placeholder_end

        @StringRes val DELETE_EVENT_TITLE = R.string.calendar_delete_event_title
        @StringRes val DELETE_EVENT_DESC = R.string.calendar_delete_event_desc
        @StringRes val DELETE_EVENT_BUTTON = R.string.calendar_delete_event_button

        @StringRes val TIME_RANGE_COMPACT = R.string.calendar_time_range_compact
    }
}

