package li.doerf.hacked.db.daos

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import li.doerf.hacked.db.entities.Account

@Dao
interface AccountDao {

    @Insert
    fun insert(vararg entities: Account): List<Long>

    @Update
    fun update(entity: Account)

    @Delete
    fun delete(entity: Account): Int

    @Query("SELECT * FROM accounts ORDER BY name")
    fun getAll(): List<Account>

    @Query("SELECT COUNT(*) FROM accounts")
    fun countAll(): Int

    @Query("SELECT * FROM accounts ORDER BY is_hacked DESC, name")
    fun getAllLD(): LiveData<List<Account>>

    @Query("SELECT * FROM accounts where _id=:anId")
    fun findById(anId: Long?): List<Account>

    @Query("SELECT * FROM accounts where _id=:anId")
    fun findByIdFlow(anId: Long?): Flow<Account?>

    @Query("SELECT * FROM accounts where name=:name")
    fun findByName(name: String?): List<Account>

    @Query("SELECT count(*) FROM accounts where name=:aName")
    fun countByName(aName: String?): Int

    @Query("SELECT * FROM accounts ORDER BY last_checked DESC LIMIT 1")
    fun getLastChecked(): LiveData<Account?>
}
