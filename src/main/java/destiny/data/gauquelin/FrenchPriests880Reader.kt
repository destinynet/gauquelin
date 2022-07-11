/**
 * Created by smallufo on 2022-07-11.
 */
package destiny.data.gauquelin

import mu.KotlinLogging
import java.time.LocalDateTime


class FrenchPriests880Reader {

  val logger = KotlinLogging.logger { }

  fun read() {
    {}.javaClass.getResourceAsStream("FrenchPriests880.txt")!!.bufferedReader().useLines { sequence ->
      sequence
        .filterNot { it.startsWith("#") }
        .filterNot { it.isEmpty() }
        .map { line ->
          parseLine(line)
        }
    }
  }

  private fun parseLine(line: String): GPerson2 {
    val tokens = line.split("\t").toList()
    val num = tokens[0].toInt()
    val year = tokens[1].toInt()
    val month = tokens[2].toInt()
    val day = tokens[3].toInt()
    val (hour,min) = tokens[4].split(":").let { list ->
      list[0].toInt() to list[1].toInt()
    }
    val lmt = LocalDateTime.of(year, month, day, hour, min)
    // code of birthplace
    val code = tokens[5]
    val lat = ParseTools.parseLat(tokens[6])
    val lng = ParseTools.parseLng(tokens[7])
    val name = tokens[8]
    //GPerson2(null , num, name , null , lmt , )
    TODO()
  }
}
