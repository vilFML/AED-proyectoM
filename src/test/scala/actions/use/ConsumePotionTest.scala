package cl.uchile.dcc
package actions

import actions.use.ConsumePotion
import persons.Enemy
import persons.characters.Knight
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

  test("Consume Potion dispatches successfully to target") {
    action.doAction(knight, enemy)
  }
}