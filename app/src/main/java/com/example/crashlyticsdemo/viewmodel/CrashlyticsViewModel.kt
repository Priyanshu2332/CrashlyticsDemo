package com.example.crashlyticsdemo.viewmodel

import androidx.lifecycle.ViewModel
import com.example.crashlyticsdemo.data.CrashlyticsRepository

class CrashlyticsViewModel : ViewModel() {

    private val repository = CrashlyticsRepository()

    fun generateFatalCrash() {
        repository.generateFatalCrash()
    }

    fun generateNonFatalException() {
        repository.generateNonFatalException()
    }
}
