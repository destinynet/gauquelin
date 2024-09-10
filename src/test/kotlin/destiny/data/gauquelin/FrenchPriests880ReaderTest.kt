/**
 * Created by smallufo on 2022-07-11.
 */
package destiny.data.gauquelin

import destiny.tools.KotlinLogging
import kotlin.test.Test
import kotlin.test.assertEquals

internal class FrenchPriests880ReaderTest {
  val logger = KotlinLogging.logger { }

  @Test
  fun count() {
    val reader = FrenchPriests880Reader()
    assertEquals(880, reader.read().size)
  }
}
