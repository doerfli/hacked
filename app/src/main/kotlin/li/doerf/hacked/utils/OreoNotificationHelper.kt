package li.doerf.hacked.utils

import android.annotation.TargetApi
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.graphics.Color
import android.os.Build
import li.doerf.hacked.R

/**
 * Created by moo on 08.10.17.
 */
@TargetApi(Build.VERSION_CODES.O)
class OreoNotificationHelper(private val context: Context) {

    fun createNotificationChannel() {
        createChannel(CHANNEL_ID, R.string.channel_name)
    }

    fun createGeneralNotificationChannel() {
        createChannel(CHANNEL_ID_GENERAL, R.string.channel_name_general)
    }

    private fun createChannel(id: String, nameRes: Int) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager?
        // The user-visible name of the channel.
        val name: CharSequence = context.getString(nameRes)
        val channel = NotificationChannel(id, name, NotificationManager.IMPORTANCE_DEFAULT)
        channel.enableLights(true)
        // Sets the notification light color for notifications posted to this
        // channel, if the device supports this feature.
        channel.lightColor = Color.RED
        notificationManager?.createNotificationChannel(channel)
    }

    companion object {
        const val CHANNEL_ID = "my_channel_01"
        const val CHANNEL_ID_GENERAL = "my_channel_02"
    }
}
