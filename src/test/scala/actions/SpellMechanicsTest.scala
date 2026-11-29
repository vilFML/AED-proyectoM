package cl.uchile.dcc
package actions

import actions.offensive.{Meteor, Thunder}
import actions.support.{Cure, Purification}
import entities.Enemy
import entities.characters.Knight
import entities.characters.magic.{BlackMage, WhiteMage}
import exceptions.specializations.{DefeatedUnitException, InsufficientManaException, InvalidActionException, InvalidTargetException, MissingWeaponException}
import items.weapons.magical.{Rod, Wand}

import munit.FunSuite

import scala.compiletime.uninitialized

class SpellMechanicsTest extends FunSuite {

  var blackMage: BlackMage = uninitialized
  var whiteMage: WhiteMage = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    blackMage = new BlackMage()
    whiteMage = new WhiteMage()
    knight = new Knight()
    enemy = new Enemy()
  }

  test("Thunder damages an enemy and spends mana") {
    blackMage.equipWeapon(new Rod())

    blackMage.doAction(new Thunder, enemy)

    assertEquals(enemy.healthPoints, 40)
    assertEquals(blackMage.currentMana, 85)
  }

  test("Meteor damages an enemy and spends mana") {
    blackMage.equipWeapon(new Rod())

    blackMage.doAction(new Meteor, enemy)

    assertEquals(enemy.healthPoints, 30)
    assertEquals(blackMage.currentMana, 70)
  }

  test("Cure heals a friendly unit and spends mana") {
    whiteMage.equipWeapon(new Wand())
    knight.healthPoints = 50

    whiteMage.doAction(new Cure, knight)

    assertEquals(knight.healthPoints, 100)
    assertEquals(whiteMage.currentMana, 90)
  }

  test("Purification spends mana when the target is an enemy") {
    whiteMage.equipWeapon(new Wand())

    whiteMage.doAction(new Purification, enemy)

    assertEquals(whiteMage.currentMana, 90)
  }

  test("casting a spell without a magical weapon throws MissingWeaponException") {
    intercept[MissingWeaponException] {
      blackMage.doAction(new Thunder, enemy)
    }
  }

  test("casting a spell with insufficient mana throws InsufficientManaException") {
    blackMage.equipWeapon(new Rod())
    blackMage.spendMana(90)

    intercept[InsufficientManaException] {
      blackMage.doAction(new Thunder, enemy)
    }
  }

  test("Cure without a magical weapon throws MissingWeaponException") {
    intercept[MissingWeaponException] {
      whiteMage.doAction(new Cure, knight)
    }
  }

  test("Cure with insufficient mana throws InsufficientManaException") {
    whiteMage.equipWeapon(new Wand())
    whiteMage.spendMana(95)

    intercept[InsufficientManaException] {
      whiteMage.doAction(new Cure, knight)
    }
  }

  test("a black mage cannot cast Cure") {
    blackMage.equipWeapon(new Rod())

    intercept[InvalidActionException] {
      blackMage.doAction(new Cure, knight)
    }
  }

  test("a black mage cannot cast Purification") {
    blackMage.equipWeapon(new Rod())

    intercept[InvalidActionException] {
      blackMage.doAction(new Purification, enemy)
    }
  }

  test("a white mage cannot cast Thunder") {
    whiteMage.equipWeapon(new Wand())

    intercept[InvalidActionException] {
      whiteMage.doAction(new Thunder, enemy)
    }
  }

  test("a white mage cannot cast Meteor") {
    whiteMage.equipWeapon(new Wand())

    intercept[InvalidActionException] {
      whiteMage.doAction(new Meteor, enemy)
    }
  }

  test("an enemy rejects Cure") {
    whiteMage.equipWeapon(new Wand())

    intercept[InvalidTargetException] {
      whiteMage.doAction(new Cure, enemy)
    }
  }

  test("a knight rejects Purification") {
    whiteMage.equipWeapon(new Wand())

    intercept[InvalidTargetException] {
      whiteMage.doAction(new Purification, knight)
    }
  }

  test("Purification leaves the target health unchanged") {
    whiteMage.equipWeapon(new Wand())
    val before = enemy.healthPoints
    whiteMage.doAction(new Purification, enemy)
    assertEquals(enemy.healthPoints, before)
    assertEquals(whiteMage.currentMana, 90)
  }

  test("Meteor without a magical weapon throws MissingWeaponException") {
    intercept[MissingWeaponException] {
      blackMage.doAction(new Meteor, enemy)
    }
  }

  test("Cure on a defeated target throws DefeatedUnitException") {
    whiteMage.equipWeapon(new Wand())
    knight.healthPoints = 0
    intercept[DefeatedUnitException] {
      whiteMage.doAction(new Cure, knight)
    }
  }
}
