package cl.uchile.dcc
package persons.characters

import munit.FunSuite
import scala.compiletime.uninitialized

class KnightTest extends FunSuite {
  var character: Knight = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    character = new Knight("Arthur")
  }

  test("Knight initialization and properties") {
    assertEquals(character.name, "Arthur")
    assertEquals(character.role, "Knight")
    assertEquals(character.healthPoints, 100)
    assertEquals(character.attackPoints, 25)
    assertEquals(character.defensePoints, 20)
    assertEquals(character.getWeight, 50f)
    assertEquals(character.attackType, "Physical")
    assertEquals(character.allowedWeaponCategories, Set("Sword"))
    assertEquals(character.getHostility, false)
    assertEquals(character.isEnemy, false)
  }
}