package cl.uchile.dcc
package factories.characters

import actions.offensive.Thunder
import munit.FunSuite

import scala.compiletime.uninitialized

class BlackMageFactoryTest extends FunSuite:
  var factory: BlackMageFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new BlackMageFactory

  test("BlackMageFactory passes the name and role through"):
    val unit = factory.make("Morgana")

    assertEquals(unit.name, "Morgana")
    assertEquals(unit.toString, "Black Mage(Morgana)")

  test("BlackMageFactory creates an armed black mage with the expected stats"):
    val unit = factory.make("Morgana")

    assertEquals(unit.healthPoints, 75)
    assertEquals(unit.attackPoints, 20)
    assertEquals(unit.defensePoints, 15)
    assertEquals(unit.getWeight, 20f)
    assertEquals(unit.getMaxActionPoints, 22.5f)
    assertEquals(unit.getCurrentActionPoints, unit.getMaxActionPoints)

  test("BlackMageFactory makes a unit that can cast Thunder"):
    val blackMage = factory.make("Morgana")
    val enemy = new EnemyFactory().make("Foe")

    blackMage.doAction(new Thunder, enemy)

    assert(enemy.healthPoints < 100)
