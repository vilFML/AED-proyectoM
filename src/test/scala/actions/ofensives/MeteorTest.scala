package cl.uchile.dcc
package actions

import actions.ofensives.Meteor
import items.weapons.magical.Rod
import persons.Enemy
import persons.characters.magicChars.BlackMage
import exceptions.specializations.{DefeatedUnitException, InsufficientManaException, MissingWeaponException}
import munit.FunSuite
import scala.compiletime.uninitialized

class MeteorTest extends FunSuite {
  var action: Meteor = uninitialized
  var blackMage: BlackMage = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    action = new Meteor()
    blackMage = new BlackMage()
    enemy = new Enemy()
  }

  test("Meteor action name is Meteor") {
    assertEquals(action.getActionName, "Meteor")
  }

  test("Meteor throws MissingWeaponException if source has no magical weapon") {
    intercept[MissingWeaponException] {
      action.doAction(blackMage, enemy)
    }
  }

  test("Meteor throws InsufficientManaException if source lacks mana") {
    blackMage.equipWeapon(new Rod())
    blackMage.spendMana(90) // 10 mana remaining, Meteor costs 30
    intercept[InsufficientManaException] {
      action.doAction(blackMage, enemy)
    }
  }

  test("Meteor applies damage and spends mana when valid") {
    blackMage.equipWeapon(new Rod())
    val initialMana = blackMage.currentMana
    action.doAction(blackMage, enemy)
    assertEquals(blackMage.currentMana, initialMana - 30)
    assert(enemy.healthPoints < 100)
  }

  test("Meteor throws DefeatedUnitException if source or target is defeated") {
    blackMage.equipWeapon(new Rod())
    enemy.healthPoints = 0
    intercept[DefeatedUnitException] {
      action.doAction(blackMage, enemy)
    }
  }
}