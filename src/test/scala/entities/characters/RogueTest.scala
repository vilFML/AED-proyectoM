package cl.uchile.dcc
package persons.characters

import munit.FunSuite
import scala.compiletime.uninitialized

class RogueTest extends FunSuite {
  var character: Rogue = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    character = new Rogue("Valera")
  }

  test("Rogue initialization and properties") {
    assertEquals(character.name, "Valera")
    assertEquals(character.role, "Rogue")
    assertEquals(character.healthPoints, 50)
    assertEquals(character.attackPoints, 35)
    assertEquals(character.defensePoints, 5)
    assertEquals(character.getWeight, 10f)
    assertEquals(character.attackType, "Physical")
    assertEquals(character.allowedWeaponCategories, Set("Dagger"))
    assertEquals(character.getHostility, false)
    assertEquals(character.isEnemy, false)
  }
}