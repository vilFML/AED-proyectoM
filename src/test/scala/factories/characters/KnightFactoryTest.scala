package cl.uchile.dcc
package factories.characters

import actions.offensive.Attack
import exceptions.specializations.InvalidWeaponException
import factories.weapons.{BowFactory, WeaponFactory}
import items.weapons.Weapon
import items.weapons.physical.Sword
import munit.FunSuite

import scala.compiletime.uninitialized

/**
 * Weapon factory stub that counts how many times it is called.
 */
class CountingWeaponFactory extends WeaponFactory:
  var calls: Int = 0

  override def make(): Weapon =
    calls += 1
    new Sword

class KnightFactoryTest extends FunSuite:
  var factory: KnightFactory = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    factory = new KnightFactory

  test("KnightFactory passes the name and role through"):
    val unit = factory.make("Arthur")

    assertEquals(unit.name, "Arthur")
    assertEquals(unit.toString, "Knight(Arthur)")

  test("KnightFactory creates an armed knight with the expected stats"):
    val unit = factory.make("Arthur")

    assertEquals(unit.healthPoints, 100)
    assertEquals(unit.attackPoints, 25)
    assertEquals(unit.defensePoints, 20)
    assertEquals(unit.getWeight, 50f)
    assertEquals(unit.getMaxActionPoints, 55f)
    assertEquals(unit.getCurrentActionPoints, unit.getMaxActionPoints)

  test("KnightFactory makes a unit that can attack"):
    val knight = factory.make("Arthur")
    val enemy = new EnemyFactory().make("Foe")

    knight.doAction(new Attack, enemy)

    assert(enemy.healthPoints < 100)

  test("the armed template calls the weapon factory exactly once"):
    val weaponFactory = new CountingWeaponFactory
    val armedFactory = new KnightFactory(weaponFactory)

    armedFactory.make("Arthur")

    assertEquals(weaponFactory.calls, 1)

  test("KnightFactory rejects an incompatible weapon"):
    intercept[InvalidWeaponException] {
      new KnightFactory(new BowFactory).make("Arthur")
    }
