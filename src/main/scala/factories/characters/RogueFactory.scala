package cl.uchile.dcc
package factories.characters

import entities.Entity
import entities.characters.Rogue
import factories.weapons.{DaggerFactory, WeaponFactory}

/**
 * Creates rogues armed with daggers.
 * Clients: RandomPartyFactory.
 * @param weaponFactory factory for the rogue's weapon, a dagger factory by default
 */
class RogueFactory(weaponFactory: WeaponFactory = new DaggerFactory)
    extends AbstractArmedCharacterFactory(weaponFactory):
  /**
   * Creates an unarmed rogue.
   * @param name unique unit name
   * @return a new rogue
   */
  override protected def newCharacter(name: String): Entity = new Rogue(name)
