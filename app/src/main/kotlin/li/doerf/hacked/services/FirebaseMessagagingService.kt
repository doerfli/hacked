package li.doerf.hacked.services

import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.Constraints
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.google.gson.Gson
import li.doerf.hacked.R
import li.doerf.hacked.activities.NavActivity
import li.doerf.hacked.remote.hibp.HIBPAccountResponseWorker
import li.doerf.hacked.utils.NotificationHelper
import li.doerf.hacked.utils.OreoNotificationHelper

class FirebaseMessagagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        Log.d(TAG, "received message: " + remoteMessage.data.toString())
        if (remoteMessage.data.containsKey("type")) {
            if (remoteMessage.data["type"] == "hibp-response") {
                Log.d(TAG, "processing hibp-response")
                processHibpResponse(remoteMessage.data["account"], remoteMessage.data["response"])
            }
        } else {
            remoteMessage.notification?.let { showNotification(it) }
        }
    }

    private fun processHibpResponse(account: String?, responseStr: String?) {
        Log.d(TAG, "processHibpResponse for account: $account")
        val breaches = mutableListOf<String?>()
        if (!responseStr.isNullOrEmpty()) {
            try {
                @Suppress("UNCHECKED_CAST")
                val response = Gson().fromJson(responseStr, List::class.java) as List<Map<String, Any?>?>?
                if (response != null) {
                    for (e in response) {
                        if (e != null && e.containsKey("Name")) {
                            breaches.add(e["Name"] as String?)
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "error parsing responseStr: $responseStr", e)
                FirebaseCrashlytics.getInstance().recordException(e)
                // don't enqueue with an empty breach list - that would mark the account as
                // checked-and-clean even though the server actually reported data we failed to parse
                return
            }
        }

        val inputData = Data.Builder()
            .putStringArray(HIBPAccountResponseWorker.KEY_BREACHES, breaches.toTypedArray())
            .putString(HIBPAccountResponseWorker.KEY_ACCOUNT, account)
            .build()

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val workerRequest = OneTimeWorkRequest.Builder(HIBPAccountResponseWorker::class.java)
            .setInputData(inputData)
            .setConstraints(constraints)
            .build()
        WorkManager.getInstance(applicationContext)
            .enqueueUniqueWork("hibp-response", ExistingWorkPolicy.APPEND_OR_REPLACE, workerRequest)
        Log.d(TAG, "enqueued hibp-response worker for account: $account")
    }

    private fun showNotification(remoteNotification: RemoteMessage.Notification) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            OreoNotificationHelper(applicationContext).createGeneralNotificationChannel()
        }

        val builder = NotificationCompat.Builder(applicationContext, OreoNotificationHelper.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(remoteNotification.title)
            .setContentText(remoteNotification.body)
            .setChannelId(OreoNotificationHelper.CHANNEL_ID_GENERAL)
            .setOnlyAlertOnce(true)
            .setAutoCancel(true)

        // TODO navigate directly to breaches
        val showBreachDetails = Intent(applicationContext, NavActivity::class.java)
        val resultPendingIntent = PendingIntent.getActivity(
            applicationContext,
            0,
            showBreachDetails,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_ONE_SHOT
        )
        builder.setContentIntent(resultPendingIntent)

        NotificationHelper.notify(applicationContext, builder.build())
    }

    companion object {
        private const val TAG = "FirebaseMessagagingServ"
    }
}
