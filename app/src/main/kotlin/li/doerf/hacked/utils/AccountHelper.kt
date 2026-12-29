package li.doerf.hacked.utils

import android.content.Context
import li.doerf.hacked.db.AppDatabase
import li.doerf.hacked.db.entities.Account

class AccountHelper(context: Context) {

    private val breachDao = AppDatabase.get(context).breachDao

    fun updateBreachCounts(account: Account) {
        val breaches = breachDao.findByAccount(account.id)
        account.numBreaches = breaches.size
        account.numAcknowledgedBreaches = breaches.count { it.acknowledged == true }
    }
}
