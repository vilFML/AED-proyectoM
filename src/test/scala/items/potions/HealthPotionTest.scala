package cl.uchile.dcc
package items.potions

import munit.FunSuite
import scala.compiletime.uninitialized

class HealthPotionTest extends FunSuite {
  var potion: HealthPotion = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new HealthPotion()
  }

  test("HealthPotion initialization and properties") {
    assertEquals(potion.name, "Health Potion")
    assertEquals(potion.points, 10)
  }
}