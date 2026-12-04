package cl.uchile.dcc
package factories.weapons

import munit.FunSuite

import scala.compiletime.uninitialized

class SwordFactoryTest extends FunSuite:
  var factory: SwordFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new SwordFactory

  test("SwordFactory makes a sword with the expected properties"):
    val weapon = factory.make()

    assertEquals(weapon.name, "Sword")
    assertEquals(weapon.category, "Sword")
    assertEquals(weapon.damageType, "Physical")
    assertEquals(weapon.damagePoints, 30)
    assertEquals(weapon.getWeight, 10.0f)

  test("SwordFactory returns a fresh sword on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
