package cl.uchile.dcc
package actions

import actions.offensive.Attack
import entities.Enemy
import entities.characters.Knight
import exceptions.specializations.{DefeatedUnitException, MissingWeaponException}
import items.weapons.physical.Sword

import munit.FunSuite

import scala.compiletime.uninitialized

class AttackMechanicsTest extends FunSuite {

  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight()
    enemy = new Enemy()
  }

  test("an armed knight damages an enemy") {
    knight.equipWeapon(new Sword())

    knight.doAction(new Attack, enemy)

    assertEquals(enemy.healthPoints, 63)
  }

  test("attacking without a weapon throws MissingWeaponException") {
    intercept[MissingWeaponException] {
      knight.doAction(new Attack, enemy)
    }
  }

  test("attacking a defeated target throws DefeatedUnitException") {
    knight.equipWeapon(new Sword())
    enemy.healthPoints = 0

    intercept[DefeatedUnitException] {
      knight.doAction(new Attack, enemy)
    }
  }

  test("unequipping a weapon recalculates action points and blocks attacks") {
    knight.equipWeapon(new Sword())
    assertEquals(knight.getMaxActionPoints, 55f)

    knight.unequipWeapon()

    assertEquals(knight.getMaxActionPoints, 50f)
    intercept[MissingWeaponException] {
      knight.doAction(new Attack, enemy)
    }
  }
}
