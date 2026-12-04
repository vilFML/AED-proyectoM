package cl.uchile.dcc
package factories.weapons

import items.weapons.physical.Sword

/**
 * Creates swords.
 * Clients: KnightFactory.
 */
class SwordFactory extends WeaponFactory:
  /**
   * Creates a new sword.
   * @return a fresh sword instance
   */
  override def make(): Sword = new Sword
