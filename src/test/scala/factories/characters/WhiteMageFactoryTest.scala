package cl.uchile.dcc
package factories.characters

import actions.support.Cure
import munit.FunSuite

import scala.compiletime.uninitialized

class WhiteMageFactoryTest extends FunSuite:
  var factory: WhiteMageFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new WhiteMageFactory

  test("WhiteMageFactory passes the name and role through"):
    val unit = factory.make("Iris")

    assertEquals(unit.name, "Iris")
    assertEquals(unit.toString, "White Mage(Iris)")

  test("WhiteMageFactory creates an armed white mage with the expected stats"):
    val unit = factory.make("Iris")

    assertEquals(unit.healthPoints, 75)
    assertEquals(unit.attackPoints, 5)
    assertEquals(unit.defensePoints, 30)
    assertEquals(unit.getWeight, 15f)
    assertEquals(unit.getMaxActionPoints, 16.25f)
    assertEquals(unit.getCurrentActionPoints, unit.getMaxActionPoints)

  test("WhiteMageFactory makes a unit that can cast Cure"):
    val whiteMage = factory.make("Iris")
    val knight = new KnightFactory().make("Ally")

    whiteMage.doAction(new Cure, knight)

    assert(knight.healthPoints >= 100)
