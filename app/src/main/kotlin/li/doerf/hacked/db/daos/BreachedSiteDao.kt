package li.doerf.hacked.db.daos

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import li.doerf.hacked.db.entities.BreachedSite

@Dao
interface BreachedSiteDao {

    @Insert
    fun insert(vararg entities: BreachedSite): List<Long>

    @Update
    fun update(entity: BreachedSite): Int

    @Delete
    fun delete(vararg entity: BreachedSite): Int

    @Query("SELECT * FROM breached_sites WHERE name=:name LIMIT 1")
    fun getByName(name: String?): BreachedSite?

    @Query("SELECT * FROM breached_sites ORDER BY name")
    fun getAll(): List<BreachedSite>

    @Query("SELECT * FROM breached_sites ORDER BY name")
    fun getAllLD(): LiveData<List<BreachedSite>>

    @Query("SELECT * FROM breached_sites ORDER BY pwn_count DESC")
    fun getAllByPwnCountLD(): LiveData<List<BreachedSite>>

    @Query("SELECT * FROM breached_sites ORDER BY added_date DESC")
    fun getAllByDateAddedLD(): LiveData<List<BreachedSite>>

    @Query("SELECT * FROM breached_sites WHERE name LIKE :name ORDER BY name")
    fun getAllByName(name: String?): LiveData<List<BreachedSite>>

    @Query("SELECT * FROM breached_sites ORDER BY pwn_count DESC LIMIT 20")
    fun listTop20(): LiveData<List<BreachedSite>>

    @Query("SELECT * FROM breached_sites ORDER BY added_date DESC LIMIT 3")
    fun listMostRecent(): LiveData<List<BreachedSite>>
}
