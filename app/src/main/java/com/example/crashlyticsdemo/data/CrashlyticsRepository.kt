package com.example.crashlyticsdemo.data

import com.google.firebase.crashlytics.FirebaseCrashlytics

class CrashlyticsRepository {
    private val crashlytics = FirebaseCrashlytics.getInstance()

    // Generates an uncaught NullPointerException.
    fun generateFatalCrash() {

        crashlytics.setCustomKey("test_type", "fatal")
        crashlytics.setCustomKey("screen_name", "CrashlyticsScreen")
        crashlytics.setCustomKey("exception_source", "generateFatalCrash")

        crashlytics.log("User triggered the fatal crash test")

        val name: String? = null

        // This throws NullPointerException.
        // We intentionally do not catch it.
        name!!.length
    }

    // Generates and reports a caught NullPointerException.
    fun generateNonFatalException() {

        crashlytics.setCustomKey("test_type", "non_fatal")
        crashlytics.setCustomKey("screen_name", "CrashlyticsScreen")
        crashlytics.setCustomKey("exception_source", "generateNonFatalException")

        crashlytics.log("User triggered the non-fatal exception test")

        try {

            val name: String? = null

            // generates NullPointerException.
            name!!.length

        } catch (exception: NullPointerException) {

            // Manually report the caught exception
            crashlytics.recordException(exception)
        }
    }
}
