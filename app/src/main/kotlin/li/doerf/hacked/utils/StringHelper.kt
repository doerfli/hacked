package li.doerf.hacked.utils

import java.text.NumberFormat
import java.util.Locale

/**
 * Created by moo on 23.02.18.
 */
object StringHelper {

    fun addDigitSeperator(numberString: String): String =
        NumberFormat.getNumberInstance(Locale.US).format(numberString.toLong())

    fun join(strings: Array<String>, joinStr: String): String = strings.joinToString(joinStr)
}
