package cl.uchile.dcc
package factories.characters

import entities.Entity
import entities.characters.Archer
import factories.weapons.{BowFactory, WeaponFactory}

/**
 * Creates archers armed with bows.
 * Clients: RandomPartyFactory.
 * @param weaponFactory factory for the archer's weapon, a bow factory by default
 */
class ArcherFactory(weaponFactory: WeaponFactory = new BowFactory)
    extends AbstractArmedCharacterFactory(weaponFactory):
  /**
   * Creates an unarmed archer.
   * @param name unique unit name
   * @return a new archer
   */
  override protected def newCharacter(name: String): Entity = new Archer(name)
