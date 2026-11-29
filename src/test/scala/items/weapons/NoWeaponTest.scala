package cl.uchile.dcc
package items.weapons

import actions.offensive.Attack
import entities.characters.Knight
import exceptions.specializations.MissingWeaponException
import items.weapons.physical.Sword

import munit.FunSuite

import scala.compiletime.uninitialized

class NoWeaponTest extends FunSuite {

  var noWeapon: NoWeapon = uninitialized
  var knight: Knight = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    noWeapon = new NoWeapon()
    knight = new Knight()
  }

  test("NoWeapon initialization and properties") {
    assertEquals(noWeapon.name, "No Weapon")
    assertEquals(noWeapon.category, "None")
    assertEquals(noWeapon.damageType, "None")
    assertEquals(noWeapon.damagePoints, 0)
    assertEquals(noWeapon.getWeight, 0f)
  }

  test("NoWeapon cannot attack") {
    intercept[MissingWeaponException] {
      noWeapon.allowAttack()
    }
  }

  test("NoWeapon cannot cast spells") {
    intercept[MissingWeaponException] {
      noWeapon.allowSpell()
    }
  }

  test("equipping NoWeapon removes the current weapon") {
    knight.equipWeapon(new Sword())

    knight.equipWeapon(new NoWeapon())

    assertEquals(knight.getMaxActionPoints, 50f)
    intercept[MissingWeaponException] {
      knight.doAction(new Attack, new Knight())
    }
  }
}
