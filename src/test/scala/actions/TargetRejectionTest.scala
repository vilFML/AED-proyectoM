package cl.uchile.dcc
package actions

import actions.offensive.Attack
import actions.support.Cure
import actions.use.{ConsumePotion, EquipWeapon}
import entities.Enemy
import entities.characters.Knight
import entities.characters.magic.WhiteMage
import exceptions.specializations.InvalidTargetException
import items.potions.HealthPotion
import items.weapons.magical.Wand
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

  test("a weapon rejects a Cure action") {
    val whiteMage = new WhiteMage()
    whiteMage.equipWeapon(new Wand())
    intercept[InvalidTargetException] {
      whiteMage.doAction(new Cure, new Sword())
    }
  }

  test("a panel rejects a ConsumePotion action") {
    intercept[InvalidTargetException] {
      knight.doAction(new ConsumePotion, new SingularPanel(0, 0))
    }
  }
}
