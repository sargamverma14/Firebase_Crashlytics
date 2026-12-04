package com.sargam.crashlyticssample.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.sargam.crashlyticssample.crash.CrashReporter
import com.sargam.crashlyticssample.crash.CrashScenarios
import com.sargam.crashlyticssample.crash.FirebaseCrashReporter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CrashViewModel(private val reporter: CrashReporter) : ViewModel() {

    constructor() : this(FirebaseCrashReporter())

    var status by mutableStateOf("No exception generated yet.")
        private set
    val time: String = SimpleDateFormat("dd-MM-yyyy HH:mm:ss z", Locale.US).format(Date())
    private var nonFatalCount = 0

    fun generateFatalCrash() {
        addContext(scenario = "fatal_missing_profile_name", type = "fatal")
        reporter.log("Fatal crash requested by user. About to read a null profile name.")
        CrashScenarios.readMissingProfileName()
    }

    fun generateNonFatalException() {
        addContext(scenario = "non_fatal_missing_payment_reference", type = "non_fatal")
        reporter.log("Non-fatal requested by user. About to parse a null payment reference.")
        try {
            CrashScenarios.parseMissingPaymentReference()
        } catch (e: NullPointerException) {
            reporter.log("NullPointerException caught, recording as non-fatal.")
            reporter.recordNonFatal(e)
            nonFatalCount++
            status = "Non-fatal #$nonFatalCount recorded. The app is still running."
        }
    }

    private fun addContext(scenario: String, type: String) {
        reporter.setKey("screen", "CrashTestScreen")
        reporter.setKey("test_scenario", scenario)
        reporter.setKey("exception_category", type)
        reporter.setKey("triggered_time",time)
    }
}