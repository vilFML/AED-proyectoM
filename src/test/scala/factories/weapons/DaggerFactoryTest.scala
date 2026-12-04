package cl.uchile.dcc
package factories.weapons

import munit.FunSuite

import scala.compiletime.uninitialized

class DaggerFactoryTest extends FunSuite:
  var factory: DaggerFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new DaggerFactory

  test("DaggerFactory makes a dagger with the expected properties"):
    val weapon = factory.make()

    assertEquals(weapon.name, "Dagger")
    assertEquals(weapon.category, "Dagger")
    assertEquals(weapon.damageType, "Physical")
    assertEquals(weapon.damagePoints, 40)
    assertEquals(weapon.getWeight, 1.0f)

  test("DaggerFactory returns a fresh dagger on every call"):
    val first = factory.make()
    val second = factory.make()

    assert(first ne second)
