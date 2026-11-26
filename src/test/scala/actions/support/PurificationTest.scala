package cl.uchile.dcc
package actions

import actions.support.Purification
import items.weapons.magical.Wand
import persons.Enemy
import persons.characters.Knight
import persons.characters.magicChars.WhiteMage
import exceptions.specializations.InvalidTargetException
import munit.FunSuite
import scala.compiletime.uninitialized

class PurificationTest extends FunSuite {
  var action: Purification = uninitialized
  var whiteMage: WhiteMage = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    action = new Purification()
    whiteMage = new WhiteMage()
    knight = new Knight()
    enemy = new Enemy()
    whiteMage.equipWeapon(new Wand())
  }

  test("Purification action name is Purification") {
    assertEquals(action.getActionName, "Purification")
  }

  test("Purification executes on enemy target") {
    val initialMana = whiteMage.currentMana
    action.doAction(whiteMage, enemy)
    assertEquals(whiteMage.currentMana, initialMana - 10)
  }

  test("Purification throws InvalidTargetException when target is friendly") {
    intercept[InvalidTargetException] {
      action.doAction(whiteMage, knight)
    }
  }
}