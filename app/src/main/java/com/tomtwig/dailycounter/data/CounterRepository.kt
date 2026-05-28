package com.tomtwig.dailycounter.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "daily_counter_prefs")

class CounterRepository(private val context: Context) {

    val startDateFlow: Flow<LocalDate> = context.dataStore.data.map { prefs ->
        prefs[START_DATE_EPOCH_DAY]?.let(LocalDate::ofEpochDay) ?: LocalDate.now()
    }

    suspend fun setStartDate(date: LocalDate) {
        context.dataStore.edit { prefs ->
            prefs[START_DATE_EPOCH_DAY] = date.toEpochDay()
        }
    }

    suspend fun resetToToday() {
        setStartDate(LocalDate.now())
    }

    private companion object {
        val START_DATE_EPOCH_DAY = longPreferencesKey("start_date_epoch_day")
    }
}
