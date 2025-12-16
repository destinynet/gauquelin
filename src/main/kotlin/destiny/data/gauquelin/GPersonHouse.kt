/**
 * Created by smallufo at 2009/3/12 下午 9:00:18
 */
package destiny.data.gauquelin

import jakarta.persistence.*
import java.io.Serializable

@Entity
@Table(name = "house")
@Cacheable
class GPersonHouse : Serializable {
  /** 資料庫的 id  */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  var id: Long = 0

  @ManyToOne
  @JoinColumn(name = "personId", insertable = false, updatable = false)
  var gperson: GPerson? = null

  var house: String? = null

  var sun: Int = 0
  var moon: Int = 0
  var mercury: Int = 0
  var venus: Int = 0
  var mars: Int = 0
  var jupiter: Int = 0
  var saturn: Int = 0
  var uranus: Int = 0
  var neptune: Int = 0
  var pluto: Int = 0


  override fun hashCode(): Int {
    val prime = 31
    var result = 1
    result = prime * result + (if (gperson == null) 0 else gperson.hashCode())
    result = prime * result + (if (house == null) 0 else house.hashCode())
    result = prime * result + jupiter
    result = prime * result + mars
    result = prime * result + mercury
    result = prime * result + moon
    result = prime * result + neptune
    result = prime * result + pluto
    result = prime * result + saturn
    result = prime * result + sun
    result = prime * result + uranus
    result = prime * result + venus
    return result
  }

  override fun equals(obj: Any?): Boolean {
    if (this === obj) return true
    if (obj == null) return false
    if (javaClass != obj.javaClass) return false
    val other = obj as GPersonHouse
    if (gperson == null) {
      if (other.gperson != null) return false
    } else if (!gperson!!.equals(other.gperson)) return false
    if (house == null) {
      if (other.house != null) return false
    } else if (house != other.house) return false
    if (jupiter != other.jupiter) return false
    if (mars != other.mars) return false
    if (mercury != other.mercury) return false
    if (moon != other.moon) return false
    if (neptune != other.neptune) return false
    if (pluto != other.pluto) return false
    if (saturn != other.saturn) return false
    if (sun != other.sun) return false
    if (uranus != other.uranus) return false
    return venus == other.venus
  }

  override fun toString(): String {
    return "GPersonHouse [sun=$sun, moon=$moon, mercury=$mercury, venus=$venus, mars=$mars, jupiter=$jupiter, saturn=$saturn, neptune=$neptune, uranus=$uranus, pluto=$pluto]"
  }
}
