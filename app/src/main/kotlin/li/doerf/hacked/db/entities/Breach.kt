package li.doerf.hacked.db.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// all properties are nullable on purpose: the columns are nullable in the existing database schema
@Entity(tableName = "breaches")
class Breach {
    @PrimaryKey
    @ColumnInfo(name = "_id")
    var id: Long? = null

    @ColumnInfo(name = "account")
    var account: Long? = null

    @ColumnInfo(name = "name")
    var name: String? = null

    @ColumnInfo(name = "title")
    var title: String? = null

    @ColumnInfo(name = "domain")
    var domain: String? = null

    @ColumnInfo(name = "breach_date")
    var breachDate: Long? = null

    @ColumnInfo(name = "added_date")
    var addedDate: Long? = null

    @ColumnInfo(name = "modified_date")
    var modifiedDate: Long? = null

    @ColumnInfo(name = "pwn_count")
    var pwnCount: Long? = null

    @ColumnInfo(name = "description")
    var description: String? = null

    @ColumnInfo(name = "data_classes")
    var dataClasses: String? = null

    @ColumnInfo(name = "is_verified")
    var verified: Boolean? = null
        get() = field ?: false

    @ColumnInfo(name = "is_acknowledged")
    var acknowledged: Boolean? = null

    @ColumnInfo(name = "is_sensitive")
    var sensitive: Boolean? = null
        get() = field ?: false

    @ColumnInfo(name = "is_retired")
    var retired: Boolean? = null
        get() = field ?: false

    @ColumnInfo(name = "is_fabricated")
    var fabricated: Boolean? = null
        get() = field ?: false

    @ColumnInfo(name = "is_spam_list")
    var spamList: Boolean? = null
        get() = field ?: false

    @ColumnInfo(name = "logo_path")
    var logoPath: String? = null

    @ColumnInfo(name = "last_checked")
    var lastChecked: Long? = null

    fun hasAdditionalFlags(): Boolean =
        verified != true || fabricated == true || sensitive == true || spamList == true || retired == true
}
