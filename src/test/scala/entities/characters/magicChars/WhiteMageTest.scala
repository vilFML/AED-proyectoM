package cl.uchile.dcc
package persons.characters.magicChars

import items.weapons.magical.{Rod, Wand}
import exceptions.specializations.InvalidWeaponException
import munit.FunSuite
import scala.compiletime.uninitialized

class WhiteMageTest extends FunSuite {
  var whiteMage: WhiteMage = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    whiteMage = new WhiteMage("Gandalf")
  }

  test("WhiteMage initialization and properties") {
    assertEquals(whiteMage.name, "Gandalf")
    assertEquals(whiteMage.toString, "White Mage(Gandalf)")
    assertEquals(whiteMage.manaPoints, 100)
    assertEquals(whiteMage.getHostility, false)
  }

  test("WhiteMage weapon equipment restrictions") {
    assert(whiteMage.canEquip(new Wand()))
    assert(!whiteMage.canEquip(new Rod()))

    intercept[InvalidWeaponException] {
      whiteMage.equipWeapon(new Rod())
    }
  }

  test("WhiteMage mana consumption") {
    assert(whiteMage.canSpendMana(50))
    whiteMage.spendMana(30)
    assertEquals(whiteMage.currentMana, 70)
  }
}