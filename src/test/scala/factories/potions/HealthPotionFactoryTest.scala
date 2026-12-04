package cl.uchile.dcc
package factories.potions

import munit.FunSuite

import scala.compiletime.uninitialized

class HealthPotionFactoryTest extends FunSuite:
  var factory: HealthPotionFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new HealthPotionFactory

  test("HealthPotionFactory makes a health potion"):
    val potion = factory.make()

    assertEquals(potion.name, "Health Potion")
    assertEquals(potion.points, 10)

  test("HealthPotionFactory returns a fresh potion on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
