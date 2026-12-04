package cl.uchile.dcc
package factories.characters

import actions.offensive.Attack
import munit.FunSuite

import scala.compiletime.uninitialized

class ArcherFactoryTest extends FunSuite:
  var factory: ArcherFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new ArcherFactory

  test("ArcherFactory passes the name and role through"):
    val unit = factory.make("Robin")

    assertEquals(unit.name, "Robin")
    assertEquals(unit.toString, "Archer(Robin)")

  test("ArcherFactory creates an armed archer with the expected stats"):
    val unit = factory.make("Robin")

    assertEquals(unit.healthPoints, 50)
    assertEquals(unit.attackPoints, 15)
    assertEquals(unit.defensePoints, 5)
    assertEquals(unit.getWeight, 15f)
    assertEquals(unit.getMaxActionPoints, 17.5f)
    assertEquals(unit.getCurrentActionPoints, unit.getMaxActionPoints)

  test("ArcherFactory makes a unit that can attack"):
    val archer = factory.make("Robin")
    val enemy = new EnemyFactory().make("Foe")

    archer.doAction(new Attack, enemy)

    assert(enemy.healthPoints < 100)
