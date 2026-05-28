package com.tomtwig.dailycounter.ui.counter

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tomtwig.dailycounter.data.CounterRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.temporal.ChronoUnit

class CounterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CounterRepository(application)

    private val todayFlow: Flow<LocalDate> = flow {
        while (true) {
            val now = LocalDate.now()
            emit(now)
            val nextMidnight = LocalDateTime.of(now.plusDays(1), LocalTime.MIDNIGHT)
            val millisUntilMidnight = java.time.Duration
                .between(LocalDateTime.now(), nextMidnight)
                .toMillis()
                .coerceAtLeast(1_000L)
            delay(millisUntilMidnight)
        }
    }

    val daysSinceStart: StateFlow<Long> = combine(
        repository.startDateFlow,
        todayFlow
    ) { startDate, today ->
        ChronoUnit.DAYS.between(startDate, today).coerceAtLeast(0L)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = 0L
    )
}
