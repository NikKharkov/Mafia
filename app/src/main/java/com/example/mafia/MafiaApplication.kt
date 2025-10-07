package com.example.mafia

import android.app.Application
import com.example.mafia.util.REVENUECAT_API_KEY
import com.revenuecat.purchases.LogLevel
import com.revenuecat.purchases.Purchases
import com.revenuecat.purchases.PurchasesAreCompletedBy
import com.revenuecat.purchases.PurchasesConfiguration
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class MafiaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        Purchases.logLevel = LogLevel.DEBUG
        Purchases.configure(
            configuration = PurchasesConfiguration
                .Builder(
                    context = this,
                    apiKey = REVENUECAT_API_KEY
                )
                .purchasesAreCompletedBy(PurchasesAreCompletedBy.REVENUECAT)
                .appUserID(null)
                .diagnosticsEnabled(true)
                .build()
        )
    }
}