package cl.uchile.dcc
package factories.potions

import munit.FunSuite

import scala.compiletime.uninitialized

class DefensePotionFactoryTest extends FunSuite:
  var factory: DefensePotionFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new DefensePotionFactory

  test("DefensePotionFactory makes a defense potion"):
    val potion = factory.make()

    assertEquals(potion.name, "Defense Potion")
    assertEquals(potion.points, 10)

  test("DefensePotionFactory returns a fresh potion on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
