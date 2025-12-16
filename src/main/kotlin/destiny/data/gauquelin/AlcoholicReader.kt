/**
 * @author smallufo
 * Created on 2009/3/8 at 上午 1:09:39
 */
package destiny.data.gauquelin


class AlcoholicReader() : AbstractMurderAlcoholicReader("alcoholic.txt", "alcoholic") {

  companion object {
    @JvmStatic
    fun main(args: Array<String>) {
      val r: TextDataReader = AlcoholicReader()
      for (person in r.persons) {
        println(person)
      }
    }
  }
}
