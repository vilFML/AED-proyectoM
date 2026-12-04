package cl.uchile.dcc
package factories.characters

import entities.Entity
import entities.characters.magic.WhiteMage
import factories.weapons.{WandFactory, WeaponFactory}

/**
 * Creates white mages armed with wands.
 * Clients: RandomPartyFactory.
 * @param weaponFactory factory for the white mage's weapon, a wand factory by default
 */
class WhiteMageFactory(weaponFactory: WeaponFactory = new WandFactory)
    extends AbstractArmedCharacterFactory(weaponFactory):
  /**
   * Creates an unarmed white mage.
   * @param name unique unit name
   * @return a new white mage
   */
  override protected def newCharacter(name: String): Entity = new WhiteMage(name)
