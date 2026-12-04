package cl.uchile.dcc
package factories.potions

import munit.FunSuite

import scala.compiletime.uninitialized

class MagicDmgPotionFactoryTest extends FunSuite:
  var factory: MagicDmgPotionFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new MagicDmgPotionFactory

  test("MagicDmgPotionFactory makes a magic damage potion"):
    val potion = factory.make()

    assertEquals(potion.name, "Magic Damage Potion")
    assertEquals(potion.points, 10)

  test("MagicDmgPotionFactory returns a fresh potion on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
