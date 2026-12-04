package cl.uchile.dcc
package factories.potions

import munit.FunSuite

import scala.compiletime.uninitialized

class ManaPotionFactoryTest extends FunSuite:
  var factory: ManaPotionFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new ManaPotionFactory

  test("ManaPotionFactory makes a mana potion"):
    val potion = factory.make()

    assertEquals(potion.name, "Mana Potion")
    assertEquals(potion.points, 10)

  test("ManaPotionFactory returns a fresh potion on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
