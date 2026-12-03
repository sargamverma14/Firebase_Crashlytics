package com.sargam.crashlyticssample.crash

interface CrashReporter {
    fun log(message: String)
    fun setKey(key: String, value: String)
    fun recordNonFatal(throwable: Throwable)
}
