package cl.uchile.dcc
package actions

import actions.offensive.Attack
import actions.use.{ConsumePotion, EquipWeapon}
import entities.Enemy
import entities.characters.Knight
import exceptions.specializations.InvalidTargetException
import items.potions.HealthPotion
import items.weapons.physical.Sword
import map.SingularPanel

import munit.FunSuite

import scala.compiletime.uninitialized

class TargetRejectionTest extends FunSuite {

  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight()
    enemy = new Enemy()
    knight.equipWeapon(new Sword())
  }

  test("a weapon rejects an attack action") {
    intercept[InvalidTargetException] {
      knight.doAction(new Attack, new Sword())
    }
  }

  test("a potion rejects an attack action") {
    intercept[InvalidTargetException] {
      knight.doAction(new Attack, new HealthPotion())
    }
  }

  test("a panel rejects an attack action") {
    intercept[InvalidTargetException] {
      knight.doAction(new Attack, new SingularPanel(0, 0))
    }
  }

  test("a character rejects a move action as target") {
    intercept[InvalidTargetException] {
      knight.doAction(new Move, enemy)
    }
  }

  test("a character rejects an equip action as target") {
    intercept[InvalidTargetException] {
      knight.doAction(new EquipWeapon, enemy)
    }
  }

  test("a character rejects a consume action as target") {
    intercept[InvalidTargetException] {
      knight.doAction(new ConsumePotion, enemy)
    }
  }
}
