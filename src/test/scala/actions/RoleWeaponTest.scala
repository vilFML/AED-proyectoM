package cl.uchile.dcc
package actions

import entities.characters.{Archer, Knight, Rogue}
import entities.characters.magic.{BlackMage, WhiteMage}
import exceptions.specializations.InvalidWeaponException
import items.weapons.magical.{Rod, Wand}
import items.weapons.physical.{Bow, Dagger, Sword}

import munit.FunSuite

import scala.compiletime.uninitialized

class RoleWeaponTest extends FunSuite {

  var knight: Knight = uninitialized
  var archer: Archer = uninitialized
  var rogue: Rogue = uninitialized
  var blackMage: BlackMage = uninitialized
  var whiteMage: WhiteMage = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight()
    archer = new Archer()
    rogue = new Rogue()
    blackMage = new BlackMage()
    whiteMage = new WhiteMage()
  }

  test("a knight accepts a sword") {
    knight.equipWeapon(new Sword())
    assertEquals(knight.getMaxActionPoints, 55f)
  }

  test("a knight rejects a bow") {
    intercept[InvalidWeaponException] {
      knight.equipWeapon(new Bow())
    }
  }

  test("a knight rejects a dagger") {
    intercept[InvalidWeaponException] {
      knight.equipWeapon(new Dagger())
    }
  }

  test("a knight rejects a rod") {
    intercept[InvalidWeaponException] {
      knight.equipWeapon(new Rod())
    }
  }

  test("a knight rejects a wand") {
    intercept[InvalidWeaponException] {
      knight.equipWeapon(new Wand())
    }
  }

  test("an archer accepts a bow") {
    archer.equipWeapon(new Bow())
    assertEquals(archer.getMaxActionPoints, 17.5f)
  }

  test("an archer rejects a sword") {
    intercept[InvalidWeaponException] {
      archer.equipWeapon(new Sword())
    }
  }

  test("an archer rejects other weapons") {
    intercept[InvalidWeaponException] {
      archer.equipWeapon(new Dagger())
    }
    intercept[InvalidWeaponException] {
      archer.equipWeapon(new Rod())
    }
    intercept[InvalidWeaponException] {
      archer.equipWeapon(new Wand())
    }
  }

  test("a rogue accepts a dagger") {
    rogue.equipWeapon(new Dagger())
    assertEquals(rogue.getMaxActionPoints, 10.5f)
  }

  test("a rogue rejects a sword") {
    intercept[InvalidWeaponException] {
      rogue.equipWeapon(new Sword())
    }
  }

  test("a rogue rejects other weapons") {
    intercept[InvalidWeaponException] {
      rogue.equipWeapon(new Bow())
    }
    intercept[InvalidWeaponException] {
      rogue.equipWeapon(new Rod())
    }
    intercept[InvalidWeaponException] {
      rogue.equipWeapon(new Wand())
    }
  }

  test("a black mage accepts a rod") {
    blackMage.equipWeapon(new Rod())
    assertEquals(blackMage.getMaxActionPoints, 22.5f)
  }

  test("a black mage rejects a wand") {
    intercept[InvalidWeaponException] {
      blackMage.equipWeapon(new Wand())
    }
  }

  test("a black mage rejects physical weapons") {
    intercept[InvalidWeaponException] {
      blackMage.equipWeapon(new Sword())
    }
    intercept[InvalidWeaponException] {
      blackMage.equipWeapon(new Bow())
    }
    intercept[InvalidWeaponException] {
      blackMage.equipWeapon(new Dagger())
    }
  }

  test("a white mage accepts a wand") {
    whiteMage.equipWeapon(new Wand())
    assertEquals(whiteMage.getMaxActionPoints, 16.25f)
  }

  test("a white mage rejects a rod") {
    intercept[InvalidWeaponException] {
      whiteMage.equipWeapon(new Rod())
    }
  }

  test("a white mage rejects physical weapons") {
    intercept[InvalidWeaponException] {
      whiteMage.equipWeapon(new Sword())
    }
    intercept[InvalidWeaponException] {
      whiteMage.equipWeapon(new Bow())
    }
    intercept[InvalidWeaponException] {
      whiteMage.equipWeapon(new Dagger())
    }
  }
}
