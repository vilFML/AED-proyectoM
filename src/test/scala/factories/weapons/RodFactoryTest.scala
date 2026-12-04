package cl.uchile.dcc
package factories.weapons

import munit.FunSuite

import scala.compiletime.uninitialized

class RodFactoryTest extends FunSuite:
  var factory: RodFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new RodFactory

  test("RodFactory makes a rod with the expected properties"):
    val weapon = factory.make()

    assertEquals(weapon.name, "Rod")
    assertEquals(weapon.category, "Rod")
    assertEquals(weapon.damageType, "Magical")
    assertEquals(weapon.damagePoints, 30)
    assertEquals(weapon.getWeight, 5.0f)

  test("RodFactory returns a fresh rod on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
