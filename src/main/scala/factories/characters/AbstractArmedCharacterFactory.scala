package cl.uchile.dcc
package factories.characters

import entities.Entity
import factories.weapons.WeaponFactory

/**
 * Template for factories that build a character with a weapon.
 * Clients: RandomPartyFactory.
 * @param weaponFactory factory that provides the role's weapon
 */
abstract class AbstractArmedCharacterFactory(weaponFactory: WeaponFactory) extends CharacterFactory:
  /**
   * Builds the character, equips the weapon and reboots its action bar.
   * Necessary reboot for recalculating maximum action points
   * @param name unique unit name
   * @return the armed character
   */
  override def make(name: String): Entity =
    val character = newCharacter(name)
    character.equipWeapon(weaponFactory.make())
    character.rebootActionBar()
    character

  /**
   * Builds the concrete character before it is armed.
   * @param name unique unit name
   * @return a new unarmed character
   */
  protected def newCharacter(name: String): Entity
