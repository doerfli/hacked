package li.doerf.hacked.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import li.doerf.hacked.db.AppDatabase
import li.doerf.hacked.db.entities.Account

class AccountViewModel(application: Application) : AndroidViewModel(application) {

    val accountList: LiveData<List<Account>> = AppDatabase.get(application).accountDao.getAllLD()

    val lastChecked: LiveData<Account?> = AppDatabase.get(application).accountDao.getLastChecked()
}
