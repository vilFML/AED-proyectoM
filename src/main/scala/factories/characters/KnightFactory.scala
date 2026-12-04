package cl.uchile.dcc
package factories.characters

import entities.Entity
import entities.characters.Knight
import factories.weapons.{SwordFactory, WeaponFactory}

/**
 * Creates knights armed with swords.
 * Clients: RandomPartyFactory.
 * @param weaponFactory factory for the knight's weapon, a sword factory by default
 */
class KnightFactory(weaponFactory: WeaponFactory = new SwordFactory)
    extends AbstractArmedCharacterFactory(weaponFactory):
  /**
   * Creates an unarmed knight.
   * @param name unique unit name
   * @return a new knight
   */
  override protected def newCharacter(name: String): Entity = new Knight(name)
