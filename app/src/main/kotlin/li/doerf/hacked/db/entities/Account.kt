package li.doerf.hacked.db.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// all properties are nullable on purpose: the columns are nullable in the existing database schema
@Entity(tableName = "accounts")
class Account {
    @PrimaryKey
    @ColumnInfo(name = "_id")
    var id: Long? = null

    @ColumnInfo(name = "name")
    var name: String? = null

    @ColumnInfo(name = "last_checked")
    var lastChecked: Long? = null

    @ColumnInfo(name = "is_hacked")
    var hacked: Boolean? = false

    @ColumnInfo(name = "num_breaches")
    var numBreaches: Int? = null

    @ColumnInfo(name = "num_acknowledged_breaches")
    var numAcknowledgedBreaches: Int? = null

    @ColumnInfo(name = "check_requested_at")
    var checkRequestedAt: Long? = null
}
