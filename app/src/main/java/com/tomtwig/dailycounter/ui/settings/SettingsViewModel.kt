package com.tomtwig.dailycounter.ui.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tomtwig.dailycounter.data.CounterRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CounterRepository(application)

    val startDate: StateFlow<LocalDate> = repository.startDateFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = LocalDate.now()
    )

    fun setStartDate(date: LocalDate) {
        viewModelScope.launch { repository.setStartDate(date) }
    }

    fun resetToToday() {
        viewModelScope.launch { repository.resetToToday() }
    }
}
