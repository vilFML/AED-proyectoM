package cl.uchile.dcc
package actions

import actions.support.Cure
import items.weapons.magical.Wand
import persons.Enemy
import persons.characters.Knight
import persons.characters.magicChars.WhiteMage
import exceptions.specializations.InvalidTargetException
import munit.FunSuite
import scala.compiletime.uninitialized

class CureTest extends FunSuite {
  var action: Cure = uninitialized
  var whiteMage: WhiteMage = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    action = new Cure()
    whiteMage = new WhiteMage()
    knight = new Knight()
    enemy = new Enemy()
    whiteMage.equipWeapon(new Wand())
  }

  test("Cure action name is Cure") {
    assertEquals(action.getActionName, "Cure")
  }

  test("Cure heals friendly unit and consumes mana") {
    knight.healthPoints = 50
    val initialMana = whiteMage.currentMana
    action.doAction(whiteMage, knight)
    assert(knight.healthPoints > 50)
    assertEquals(whiteMage.currentMana, initialMana - 10)
  }

  test("Cure throws InvalidTargetException when target is an enemy") {
    intercept[InvalidTargetException] {
      action.doAction(whiteMage, enemy)
    }
  }
}