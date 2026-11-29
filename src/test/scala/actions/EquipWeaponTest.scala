package cl.uchile.dcc
package actions

import actions.use.EquipWeapon
import entities.characters.{Archer, Knight}
import exceptions.specializations.{InvalidTargetException, InvalidWeaponException}
import items.weapons.magical.Rod
import items.weapons.NoWeapon
import items.weapons.physical.{Bow, Sword}

import munit.FunSuite

import scala.compiletime.uninitialized

class EquipWeaponTest extends FunSuite {

  var action: EquipWeapon = uninitialized
  var knight: Knight = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    action = new EquipWeapon()
    knight = new Knight()
  }

  test("EquipWeapon action name is EquipWeapon") {
    assertEquals(obtained = action.getActionName, expected = "EquipWeapon")
  }

  test("equipping a valid weapon recalculates max action points") {
    knight.doAction(action, new Sword())
    assertEquals(obtained = knight.getMaxActionPoints, expected = 55f)
  }

  test("equipping a weapon the role cannot use throws InvalidWeaponException") {
    intercept[InvalidWeaponException] {
      knight.doAction(action, new Rod())
    }
  }

  test("equipping a target that is not a weapon throws InvalidTargetException") {
    intercept[InvalidTargetException] {
      knight.doAction(action, knight)
    }
  }

  test("an archer equips a bow through the action") {
    val archer = new Archer()
    archer.doAction(action, new Bow())
    assertEquals(archer.getMaxActionPoints, 17.5f)
  }

  test("equipping NoWeapon unequips and recalculates action points") {
    knight.doAction(action, new Sword())
    knight.doAction(action, new NoWeapon())
    assertEquals(knight.getMaxActionPoints, 50f)
  }
}
