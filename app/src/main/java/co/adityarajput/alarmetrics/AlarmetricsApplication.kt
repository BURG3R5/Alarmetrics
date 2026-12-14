package co.adityarajput.alarmetrics

import android.app.Application
import co.adityarajput.alarmetrics.data.AppContainer

class AlarmetricsApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        container = AppContainer(this)

        if (BuildConfig.DEBUG) {
            // INFO: While debugging, populate database with demo data for screenshots
            container.seedDemoData()
        }
    }
}
