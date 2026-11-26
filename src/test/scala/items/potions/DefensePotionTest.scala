package cl.uchile.dcc
package items.potions

import munit.FunSuite
import scala.compiletime.uninitialized

class DefensePotionTest extends FunSuite {
  var potion: DefensePotion = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new DefensePotion()
  }

  test("DefensePotion initialization and properties") {
    assertEquals(potion.name, "Defense Potion")
    assertEquals(potion.points, 10)
  }
}