package cl.uchile.dcc
package items.weapons.magical

import munit.FunSuite
import scala.compiletime.uninitialized

class RodTest extends FunSuite {
  var weapon: Rod = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    weapon = new Rod()
  }

  test("Rod initialization and properties") {
    assertEquals(weapon.name, "Rod")
    assertEquals(weapon.category, "Rod")
    assertEquals(weapon.damageType, "Magical")
    assertEquals(weapon.damagePoints, 30)
    assertEquals(weapon.getWeight, 5.0f)
  }
}