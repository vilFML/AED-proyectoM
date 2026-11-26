package cl.uchile.dcc
package persons.characters

import munit.FunSuite
import scala.compiletime.uninitialized

class ArcherTest extends FunSuite {
  var character: Archer = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    character = new Archer("Robin")
  }

  test("Archer initialization and properties") {
    assertEquals(character.name, "Robin")
    assertEquals(character.role, "Archer")
    assertEquals(character.healthPoints, 50)
    assertEquals(character.attackPoints, 15)
    assertEquals(character.defensePoints, 5)
    assertEquals(character.getWeight, 15f)
    assertEquals(character.attackType, "Physical")
    assertEquals(character.allowedWeaponCategories, Set("Bow"))
    assertEquals(character.getHostility, false)
    assertEquals(character.isEnemy, false)
  }
}