package cl.uchile.dcc
package items.weapons.physical

import munit.FunSuite
import scala.compiletime.uninitialized

class SwordTest extends FunSuite {
  var weapon: Sword = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    weapon = new Sword()
  }

  test("Sword initialization and properties") {
    assertEquals(weapon.name, "Sword")
    assertEquals(weapon.category, "Sword")
    assertEquals(weapon.damageType, "Physical")
    assertEquals(weapon.damagePoints, 30)
    assertEquals(weapon.getWeight, 10.0f)
  }
}