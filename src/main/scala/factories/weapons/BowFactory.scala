package cl.uchile.dcc
package factories.weapons

import items.weapons.physical.Bow

/**
 * Creates bows.
 * Clients: ArcherFactory.
 */
class BowFactory extends WeaponFactory:
  /**
   * Creates a new bow.
   * @return a fresh bow instance
   */
  override def make(): Bow = new Bow
