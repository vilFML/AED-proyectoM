package cl.uchile.dcc
package factories.weapons

import items.weapons.magical.Rod

/**
 * Creates rods.
 * Clients: BlackMageFactory.
 */
class RodFactory extends WeaponFactory:
  /**
   * Creates a new rod.
   * @return a fresh rod instance
   */
  override def make(): Rod = new Rod
