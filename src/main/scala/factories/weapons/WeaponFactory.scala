package cl.uchile.dcc
package factories.weapons

import items.weapons.Weapon

/**
 * Creates weapons.
 * Clients: the armed character factories.
 */
trait WeaponFactory:
  /**
   * Creates a new weapon.
   * @return a fresh weapon instance
   */
  def make(): Weapon
