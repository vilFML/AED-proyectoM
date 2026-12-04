package cl.uchile.dcc
package factories.characters

import actions.offensive.Attack
import munit.FunSuite

import scala.compiletime.uninitialized

class EnemyFactoryTest extends FunSuite:
  var factory: EnemyFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new EnemyFactory

  test("EnemyFactory passes the name and role through"):
    val unit = factory.make("Goblin")

    assertEquals(unit.name, "Goblin")
    assertEquals(unit.toString, "Enemy(Goblin)")

  test("EnemyFactory creates an unarmed enemy with the expected stats"):
    val unit = factory.make("Goblin")

    assertEquals(unit.healthPoints, 100)
    assertEquals(unit.attackPoints, 1)
    assertEquals(unit.defensePoints, 20)
    assertEquals(unit.getWeight, 30f)
    assertEquals(unit.getMaxActionPoints, 30f)
    assertEquals(unit.getCurrentActionPoints, unit.getMaxActionPoints)
    assertEquals(unit.getHostility, true)

  test("EnemyFactory makes a unit that can attack unarmed"):
    val enemy = factory.make("Goblin")
    val knight = new KnightFactory().make("Ally")

    enemy.doAction(new Attack, knight)

    assert(knight.healthPoints < 100)
