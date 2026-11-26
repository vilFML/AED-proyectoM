package cl.uchile.dcc
package items.potions

import munit.FunSuite
import scala.compiletime.uninitialized

class MagicDmgPotionTest extends FunSuite {
  var potion: MagicDmgPotion = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    potion = new MagicDmgPotion()
  }

  test("MagicDmgPotion initialization and properties") {
    assertEquals(potion.name, "Magic Damage Potion")
    assertEquals(potion.points, 10)
  }
}