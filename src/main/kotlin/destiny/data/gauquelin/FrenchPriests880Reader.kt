/**
 * Created by smallufo on 2022-07-11.
 */
package destiny.data.gauquelin

import destiny.core.calendar.Location
import destiny.tools.KotlinLogging
import destiny.tools.gauquelin.GPerson2
import destiny.tools.gauquelin.ParseTools
import java.time.LocalDateTime

/**
 * http://cura.free.fr/gauq/202011gdG1.html
 * 880 Birth Data of French Priests (Albi and Paris dioceses). Series G, volume 1 : from 1823 to 1920
 * Albi 以及 Paris 教區，時區都是 Europe/Paris
 *
 * 沒有時區
 * 根據資料 14 Jun 1916 , 法國第一次實施 summer time : https://www.timeanddate.com/time/change/france?year=1916
 * 應該可用 tzid = Europe/Paris 來推算
 */
class FrenchPriests880Reader {

  val logger = KotlinLogging.logger { }

  fun read(): List<GPerson2> {
    return {}.javaClass.getResourceAsStream("FrenchPriests880.txt")!!.bufferedReader().useLines { sequence ->
      sequence
        .filterNot { it.startsWith("#") }
        .filterNot { it.isEmpty() }
        .map { line ->
          parseLine(line)
        }.toList()
    }
  }

  private fun parseLine(line: String): GPerson2 {
    val tokens = line.split("\t").toList()
    val num = tokens[0].toInt()
    val year = tokens[1].toInt()
    val month = tokens[2].toInt()
    val day = tokens[3].toInt()
    val (hour, min) = tokens[4].split(":").let { list ->
      list[0].toInt() to list[1].toInt()
    }
    val lmt = LocalDateTime.of(year, month, day, hour, min)
    val tzid = "Europe/Paris"
    // code of birthplace
    val code = tokens[5]
    val lat = ParseTools.parseLat(tokens[6])
    val lng = ParseTools.parseLng(tokens[7])
    val loc = Location.of(lat, lng, tzid)
    val name = tokens[8]
    return GPerson2(null, num, name, null, lmt, loc, null, line)
  }
}
