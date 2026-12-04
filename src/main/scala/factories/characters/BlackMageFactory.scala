package cl.uchile.dcc
package factories.characters

import entities.Entity
import entities.characters.magic.BlackMage
import factories.weapons.{RodFactory, WeaponFactory}

/**
 * Creates black mages armed with rods.
 * Clients: RandomPartyFactory.
 * @param weaponFactory factory for the black mage's weapon, a rod factory by default
 */
class BlackMageFactory(weaponFactory: WeaponFactory = new RodFactory)
    extends AbstractArmedCharacterFactory(weaponFactory):
  /**
   * Creates an unarmed black mage.
   * @param name unique unit name
   * @return a new black mage
   */
  override protected def newCharacter(name: String): Entity = new BlackMage(name)
