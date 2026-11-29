package cl.uchile.dcc
package items.weapons.physical

import munit.FunSuite
import scala.compiletime.uninitialized

class BowTest extends FunSuite {
  var weapon: Bow = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    weapon = new Bow()
  }

  test("Bow initialization and properties") {
    assertEquals(weapon.name, "Bow")
    assertEquals(weapon.category, "Bow")
    assertEquals(weapon.damageType, "Physical")
    assertEquals(weapon.damagePoints, 20)
    assertEquals(weapon.getWeight, 5.0f)
  }
}