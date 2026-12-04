package cl.uchile.dcc
package factories.weapons

import munit.FunSuite

import scala.compiletime.uninitialized

class WandFactoryTest extends FunSuite:
  var factory: WandFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new WandFactory

  test("WandFactory makes a wand with the expected properties"):
    val weapon = factory.make()

    assertEquals(weapon.name, "Wand")
    assertEquals(weapon.category, "Wand")
    assertEquals(weapon.damageType, "Magical")
    assertEquals(weapon.damagePoints, 40)
    assertEquals(weapon.getWeight, 2.5f)

  test("WandFactory returns a fresh wand on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
