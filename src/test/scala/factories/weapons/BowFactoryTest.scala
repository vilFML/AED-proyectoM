package cl.uchile.dcc
package factories.weapons

import munit.FunSuite

import scala.compiletime.uninitialized

class BowFactoryTest extends FunSuite:
  var factory: BowFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new BowFactory

  test("BowFactory makes a bow with the expected properties"):
    val weapon = factory.make()

    assertEquals(weapon.name, "Bow")
    assertEquals(weapon.category, "Bow")
    assertEquals(weapon.damageType, "Physical")
    assertEquals(weapon.damagePoints, 20)
    assertEquals(weapon.getWeight, 5.0f)

  test("BowFactory returns a fresh bow on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
