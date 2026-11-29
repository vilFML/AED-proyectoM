package cl.uchile.dcc
package actions

import actions.use.ConsumePotion
import entities.Enemy
import entities.characters.Knight
import exceptions.specializations.InvalidTargetException
import items.potions.HealthPotion

import munit.FunSuite

import scala.compiletime.uninitialized

class ConsumePotionTest extends FunSuite {

  var action: ConsumePotion = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    action = new ConsumePotion()
    knight = new Knight()
    enemy = new Enemy()
  }

  test("Consume Potion action name is Consume Potion") {
    assertEquals(action.getActionName, "Consume Potion")
  }

  test("Consume Potion applies the potion effect to the source") {
    knight.healthPoints = 50
    knight.doAction(action, new HealthPotion())
    assertEquals(knight.healthPoints, 60)
  }

  test("Consuming a target that is not a potion throws InvalidTargetException") {
    intercept[InvalidTargetException] {
      knight.doAction(action, enemy)
    }
  }
}
