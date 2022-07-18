/**
 * Created by smallufo on 2018-04-06.
 */
package destiny.data.gauquelin

import destiny.core.DestinyCoreContext
import destiny.core.calendar.eightwords.IEightWords
import destiny.tools.spring.TestAppInit
import mu.KotlinLogging
import org.apache.commons.csv.CSVFormat
import org.apache.commons.csv.CSVPrinter
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.extension.ExtendWith
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.context.junit.jupiter.SpringExtension
import java.nio.file.Files
import java.nio.file.Paths
import java.time.Duration
import kotlin.io.path.absolutePathString
import kotlin.test.Test
import kotlin.test.assertEquals

@ExtendWith(SpringExtension::class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ContextConfiguration(locations = ["classpath:core.xml"], initializers = [TestAppInit::class])
class BirthAndDeath4635ReaderTest : DestinyCoreContext() {

  val logger = KotlinLogging.logger { }

  private val reader = BirthAndDeath4635Reader()

  @Test
  fun count() {
    assertEquals(4635, reader.read().size)
  }

  @Test
  fun outputToCSV() {
    val format = CSVFormat.Builder.create()
      .setHeader(
        "num", "eightWords", "age"
      )
      .build()

    val writer = Files.newBufferedWriter(Paths.get("BirthAndDeath_ew.csv").also {
      logger.info { "writing to path : ${it.absolutePathString()}" }
    })
    val printer = CSVPrinter(writer, format)

    reader.read().map { (birth , death) ->
      val id = birth.number
      val ew: IEightWords = ewContextFeature.getModel(birth.lmt, birth.loc).eightWords
      val age = Duration.between(birth.lmt, death.lmt).toDays() / 365
      Triple(id , ew.stemBranches.joinToString(""), age)
    }.map { (id, ew, age) ->
      buildList {
        add(id.toString())
        add(ew)
        add(age.toString())
      }
    }.forEach { line ->
      printer.printRecord(line)
    }
    printer.close(true)
  }

  @Test
  fun listAgeHistogram() {
    reader.read().map { (birth, death) ->
      birth to Duration.between(birth.lmt, death.lmt).toDays() / 365
    }.groupBy { (_, age) -> age }
      .toSortedMap()

      .forEach { (age, v) ->
        println("$age : ${v.size}")
      }
  }
}
