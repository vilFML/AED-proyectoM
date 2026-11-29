package cl.uchile.dcc
package items.potions

import actions.offensive.{Attack, Thunder}
import actions.use.ConsumePotion
import entities.Enemy
import entities.characters.Knight
import entities.characters.magic.BlackMage
import items.weapons.magical.Rod

import munit.FunSuite

import scala.compiletime.uninitialized

class PotionEffectsTest extends FunSuite {

  var knight: Knight = uninitialized
  var blackMage: BlackMage = uninitialized
  var consume: ConsumePotion = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight()
    blackMage = new BlackMage()
    consume = new ConsumePotion()
  }

  test("a health potion restores health points") {
    knight.healthPoints = 50

    knight.doAction(consume, new HealthPotion())

    assertEquals(knight.healthPoints, 60)
  }

  test("a mana potion restores spent mana") {
    blackMage.spendMana(30)

    blackMage.doAction(consume, new ManaPotion())

    assertEquals(blackMage.currentMana, 80)
  }

  test("a defense potion increases defense points") {
    knight.doAction(consume, new DefensePotion())

    assertEquals(knight.defensePoints, 30)
  }

  test("a magic damage potion increases magic power") {
    blackMage.doAction(consume, new MagicDmgPotion())

    assertEquals(blackMage.magicPower, 60.0)
  }

  test("a mana potion has no effect on a knight") {
    knight.healthPoints = 50

    knight.doAction(consume, new ManaPotion())

    assertEquals(knight.healthPoints, 50)
    assertEquals(knight.getMaxActionPoints, 50f)
  }

  test("a magic damage potion increases Thunder damage") {
    blackMage.equipWeapon(new Rod())
    blackMage.doAction(consume, new MagicDmgPotion())
    val target = new Enemy()
    blackMage.doAction(new Thunder, target)
    assertEquals(target.healthPoints, 30)
    assertEquals(blackMage.currentMana, 85)
  }

  test("a defense potion reduces incoming physical damage") {
    knight.doAction(consume, new DefensePotion())
    val attacker = new Enemy()
    attacker.doAction(new Attack, knight)
    assertEquals(knight.healthPoints, 100)
  }

  test("a mana potion never restores below zero spent mana") {
    blackMage.spendMana(5)
    blackMage.doAction(consume, new ManaPotion())
    assertEquals(blackMage.currentMana, 100)
  }
}
