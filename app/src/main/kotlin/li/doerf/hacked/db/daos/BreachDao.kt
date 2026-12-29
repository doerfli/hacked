package li.doerf.hacked.db.daos

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import li.doerf.hacked.db.entities.Breach

@Dao
interface BreachDao {
    @Insert
    fun insert(vararg entities: Breach): List<Long>

    @Update
    fun update(entity: Breach): Int

    @Delete
    fun delete(entity: Breach): Int

    @Query("SELECT COUNT(*) FROM breaches WHERE account=:account and is_acknowledged=0")
    fun countUnacknowledged(account: Long?): Long

    @Query("SELECT * FROM breaches WHERE _id=:id")
    fun findById(id: Long?): Breach?

    @Query("SELECT * FROM breaches WHERE account=:accountId ORDER BY is_acknowledged, breach_date DESC")
    fun findByAccount(accountId: Long?): List<Breach>

    @Query("SELECT * FROM breaches WHERE account=:accountId ORDER BY is_acknowledged, breach_date DESC")
    fun findByAccountLD(accountId: Long?): LiveData<List<Breach>>

    @Query("SELECT * FROM breaches WHERE account=:accountId ORDER BY is_acknowledged, breach_date DESC")
    fun findByAccountFlow(accountId: Long?): Flow<List<Breach>>

    @Query("SELECT * FROM breaches WHERE account=:accountId AND name=:aName ORDER BY name")
    fun findByAccountAndName(accountId: Long?, aName: String?): Breach?
}
