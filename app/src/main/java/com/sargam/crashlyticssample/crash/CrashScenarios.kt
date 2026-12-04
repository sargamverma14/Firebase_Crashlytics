package com.sargam.crashlyticssample.crash

object CrashScenarios {

    private data class UserProfile(val displayName: String?)

    fun readMissingProfileName(): Int {
        val profile = UserProfile(displayName = null)
        return profile.displayName!!.length
    }

    fun parseMissingPaymentReference(): String {
        val reference: String? = null
        return reference!!.trim()
    }
}
