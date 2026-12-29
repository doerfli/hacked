package li.doerf.hacked.utils

import android.app.Notification
import android.content.Context
import android.util.Log
import androidx.core.app.NotificationManagerCompat
import java.util.concurrent.atomic.AtomicInteger

/**
 * Created by moo on 04/12/15.
 */
object NotificationHelper {
    private const val LOGTAG = "NotificationHelper"
    private val notifyId = AtomicInteger()

    fun notify(context: Context, notification: Notification) {
        // Sets an ID for the notification
        notify(context, notification, notifyId.incrementAndGet())
    }

    // Fixed-ID variant so repeat calls (e.g. a group-summary notification) update the same
    // notification instead of stacking a new one on every call.
    fun notify(context: Context, notification: Notification, notificationId: Int) {
        // Builds the notification and issues it.
        NotificationManagerCompat.from(context).notify(notificationId, notification)
        Log.d(LOGTAG, "notification build and issued: $notificationId")
    }

    fun cancelAll(context: Context) {
        NotificationManagerCompat.from(context).cancelAll()
    }
}
