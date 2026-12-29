package li.doerf.hacked.utils

import android.content.Context
import android.preference.PreferenceManager
import android.util.Log
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkInfo
import androidx.work.WorkManager
import li.doerf.hacked.R
import li.doerf.hacked.remote.hibp.HIBPAccountCheckerWorker
import java.util.concurrent.ExecutionException
import java.util.concurrent.TimeUnit

/**
 * Created by moo on 08/09/16.
 */
object SynchronizationHelper {
    private const val LOGTAG = "SynchronizationHelper"
    private const val JOB_TAG = "hacked-background-check-job"

    fun setupInitialSync(context: Context) {
        var isScheduled = false
        try {
            val workInfos = WorkManager.getInstance(context).getWorkInfosByTag(JOB_TAG).get()
            for (wi in workInfos) {
                val state = wi.state
                if (state == WorkInfo.State.RUNNING || state == WorkInfo.State.ENQUEUED) {
                    Log.d(LOGTAG, "found scheduled work")
                    isScheduled = true
                }
            }
        } catch (e: ExecutionException) {
            Log.e(LOGTAG, "caught ExecutionException while checking status", e)
        } catch (e: InterruptedException) {
            Log.e(LOGTAG, "caught InterruptedException while checking status", e)
        }
        if (!isScheduled) {
            Log.i(LOGTAG, "no background work scheduled - need to schedule new background worker")
            scheduleSync(context)
        }
    }

    fun scheduleSync(context: Context): Boolean {
        val settings = PreferenceManager.getDefaultSharedPreferences(context)
        disableSync(context)
        var enabled = false

        if (settings.getBoolean(context.getString(R.string.pref_key_sync_enable), true)) {
            enableSync(context)
            enabled = true
        }

        return enabled
    }

    private fun enableSync(context: Context) {
        Log.d(LOGTAG, "scheduling synchronization")

        val currentIntervalHours = getCurrentIntervalHours(context)

        val settings = PreferenceManager.getDefaultSharedPreferences(context)
        val runCheckOnCellular = settings.getBoolean(context.getString(R.string.pref_key_sync_via_cellular), false)
        val networkType = if (runCheckOnCellular) NetworkType.METERED else NetworkType.UNMETERED

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(networkType)
            .build()

        val checkWork = PeriodicWorkRequest.Builder(
            HIBPAccountCheckerWorker::class.java, currentIntervalHours.toLong(), TimeUnit.HOURS
        )
            .addTag(JOB_TAG)
            .setConstraints(constraints)
            .build()
        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(JOB_TAG, ExistingPeriodicWorkPolicy.KEEP, checkWork)

        Log.i(LOGTAG, "scheduled job")
    }

    private fun disableSync(context: Context) {
        Log.d(LOGTAG, "unscheduling synchronization")
        WorkManager.getInstance(context).cancelAllWorkByTag(JOB_TAG)
        Log.i(LOGTAG, "unscheduled sync job")
    }

    /**
     * Get the current check interval in hours
     * @param context the context
     * @return the current check interval in hours
     */
    private fun getCurrentIntervalHours(context: Context): Int {
        val settings = PreferenceManager.getDefaultSharedPreferences(context)
        val intervalString = settings.getString(context.getString(R.string.pref_key_sync_interval), "everyday")

        return when (intervalString) {
            "everyday" -> 24
            "everytwodays" -> 24 * 2
            "everythreedays" -> 24 * 3
            "everyweek" -> 24 * 7
            else -> 24
        }
    }
}
