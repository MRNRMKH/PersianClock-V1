package com.example.persianclock

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/** صفحه تنظیمات قبلی دست‌نخورده در تب آخر است؛ تب‌های تقویم، فعالیت و نشان‌ها جدیدند. */
@Composable
fun AppRoot(store: SettingsStore) {
    var tab by rememberSaveable { mutableStateOf(0) }
    val items = listOf("📅" to "تقویم", "✅" to "فعالیت‌ها", "⭐" to "نشان‌ها", "⚙️" to "تنظیمات")
    Scaffold(bottomBar = {
        NavigationBar {
            items.forEachIndexed { i, (icon, label) ->
                NavigationBarItem(
                    selected = tab == i, onClick = { tab = i },
                    icon = { Text(icon) }, label = { Text(label, maxLines = 1) }
                )
            }
        }
    }) { pad ->
        Box(Modifier.padding(pad)) {
            when (tab) {
                0 -> CalendarScreen(store)
                1 -> ActivitiesScreen()
                2 -> MarkersScreen()
                else -> SettingsScreen(store)
            }
        }
    }
}
