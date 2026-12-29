package li.doerf.hacked

import android.app.Application
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.google.firebase.analytics.FirebaseAnalytics
import li.doerf.hacked.util.Analytics
import li.doerf.hacked.util.ThemeMode

/**
 * Created by moo on 25.05.17.
 */
class HackedApplication : Application(), DefaultLifecycleObserver {

    override fun onCreate() {
        super<Application>.onCreate()
        ThemeMode.apply(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
    }

    override fun onStart(owner: LifecycleOwner) {
        Log.d(TAG, "application opened")
        Analytics.instance.logEvent(FirebaseAnalytics.Event.APP_OPEN, Bundle())
    }

    companion object {
        private const val TAG = "HackedApplication"
    }
}
