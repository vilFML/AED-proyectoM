package cl.uchile.dcc
package items.weapons.magical

import munit.FunSuite
import scala.compiletime.uninitialized

class WandTest extends FunSuite {
  var weapon: Wand = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    weapon = new Wand()
  }

  test("Wand initialization and properties") {
    assertEquals(weapon.name, "Wand")
    assertEquals(weapon.category, "Wand")
    assertEquals(weapon.damageType, "Magical")
    assertEquals(weapon.damagePoints, 40)
    assertEquals(weapon.getWeight, 2.5f)
  }
}