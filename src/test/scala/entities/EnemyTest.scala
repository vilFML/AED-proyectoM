package cl.uchile.dcc
package entities

import actions.offensive.{Attack, Thunder}
import entities.characters.Knight
import exceptions.specializations.InvalidActionException

import munit.FunSuite

import scala.compiletime.uninitialized

class EnemyTest extends FunSuite {
  var enemy: Enemy = uninitialized
  var knight: Knight = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    enemy = new Enemy
    knight = new Knight
  }

  test("Enemy can output its weight"):
    assertEquals(enemy.getWeight, 30f)

  test("Enemy is always hostile."):
    assertEquals(enemy.getHostility, true)

  test("Enemy gets its max action points"):
    assertEquals(enemy.getMaxActionPoints, 30f)

  test("Enemy can attack without a weapon"):
    enemy.doAction(new Attack, knight)
    assertEquals(knight.healthPoints, 99)

  test("Enemy cannot cast Thunder"):
    intercept[InvalidActionException] {
      enemy.doAction(new Thunder, knight)
    }
}
