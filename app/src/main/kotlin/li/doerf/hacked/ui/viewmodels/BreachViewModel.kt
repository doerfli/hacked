package li.doerf.hacked.ui.viewmodels

import android.app.Application
import android.util.LongSparseArray
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import li.doerf.hacked.db.AppDatabase
import li.doerf.hacked.db.entities.Breach

class BreachViewModel(application: Application) : AndroidViewModel(application) {

    private val breachDao = AppDatabase.get(application).breachDao
    private val breachListMap = LongSparseArray<LiveData<List<Breach>>>()

    fun getBreachList(accountId: Long): LiveData<List<Breach>> {
        if (breachListMap.indexOfKey(accountId) < 0) {
            breachListMap.put(accountId, breachDao.findByAccountLD(accountId))
        }

        return breachListMap.get(accountId)
    }
}
