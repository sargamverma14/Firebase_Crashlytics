package com.sargam.crashlyticssample.crash

import com.google.firebase.crashlytics.FirebaseCrashlytics

class FirebaseCrashReporter(
    private val crashlytics: FirebaseCrashlytics = FirebaseCrashlytics.getInstance()
) : CrashReporter {

    override fun log(message: String) = crashlytics.log(message)

    override fun setKey(key: String, value: String) = crashlytics.setCustomKey(key, value)

    override fun recordNonFatal(throwable: Throwable) = crashlytics.recordException(throwable)
}
