/**
 * Created by smallufo on 2018-04-06.
 */
package destiny.data.gauquelin

import mu.KotlinLogging
import java.time.Duration
import kotlin.test.Test
import kotlin.test.assertEquals


class BirthAndDeath4635ReaderTest {

  val logger = KotlinLogging.logger { }

  @Test
  fun count() {
    assertEquals(4635, BirthAndDeath4635Reader().read().size)
  }

  @Test
  fun listAgeHistogram() {
    val reader = BirthAndDeath4635Reader()
    reader.read().map { (birth, death) ->
      birth to Duration.between(birth.lmt, death.lmt).toDays() / 365
    }.groupBy { (_, age) -> age }
      .toSortedMap()

      .forEach { (age, v) ->
        println("$age : ${v.size}")
      }
  }
}
