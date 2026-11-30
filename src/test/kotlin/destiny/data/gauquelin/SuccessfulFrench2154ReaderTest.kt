/**
 * Created by smallufo at 2009/3/17 下午 10:41:31
 */
package destiny.data.gauquelin

import destiny.tools.location.IGeocoding
import destiny.tools.location.TimeZoneService
import jakarta.inject.Inject
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.extension.ExtendWith
import destiny.tools.spring.TestAppInit
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.context.junit.jupiter.SpringExtension
import kotlin.test.Test

@ExtendWith(SpringExtension::class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ContextConfiguration(locations = ["classpath:core.xml"], initializers = [TestAppInit::class])
class SuccessfulFrench2154ReaderTest {

  @Inject
  private lateinit var geocodingGoogleImpl: IGeocoding

  @Inject
  private lateinit var timeZoneService: TimeZoneService

  @Test
  fun testSuccessfulFrench2154Reader() {
    val reader: TextDataReader = SuccessfulFrench2154Reader(geocodingGoogleImpl, timeZoneService)
    reader.persons
  }
}
