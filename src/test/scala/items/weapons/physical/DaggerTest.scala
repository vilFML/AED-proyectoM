package cl.uchile.dcc
package items.weapons.physical

import munit.FunSuite
import scala.compiletime.uninitialized

class DaggerTest extends FunSuite {
  var weapon: Dagger = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    weapon = new Dagger()
  }

  test("Dagger initialization and properties") {
    assertEquals(weapon.name, "Dagger")
    assertEquals(weapon.category, "Dagger")
    assertEquals(weapon.damageType, "Physical")
    assertEquals(weapon.damagePoints, 40)
    assertEquals(weapon.getWeight, 1.0f)
  }
}