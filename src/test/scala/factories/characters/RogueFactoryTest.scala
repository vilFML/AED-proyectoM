package cl.uchile.dcc
package factories.characters

import actions.offensive.Attack
import munit.FunSuite

import scala.compiletime.uninitialized

class RogueFactoryTest extends FunSuite:
  var factory: RogueFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new RogueFactory

  test("RogueFactory passes the name and role through"):
    val unit = factory.make("Loki")

    assertEquals(unit.name, "Loki")
    assertEquals(unit.toString, "Rogue(Loki)")

  test("RogueFactory creates an armed rogue with the expected stats"):
    val unit = factory.make("Loki")

    assertEquals(unit.healthPoints, 50)
    assertEquals(unit.attackPoints, 35)
    assertEquals(unit.defensePoints, 5)
    assertEquals(unit.getWeight, 10f)
    assertEquals(unit.getMaxActionPoints, 10.5f)
    assertEquals(unit.getCurrentActionPoints, unit.getMaxActionPoints)

  test("RogueFactory makes a unit that can attack"):
    val rogue = factory.make("Loki")
    val enemy = new EnemyFactory().make("Foe")

    rogue.doAction(new Attack, enemy)

    assert(enemy.healthPoints < 100)
