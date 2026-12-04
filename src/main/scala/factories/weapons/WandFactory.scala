package cl.uchile.dcc
package factories.weapons

import items.weapons.magical.Wand

/**
 * Creates wands.
 * Clients: WhiteMageFactory.
 */
class WandFactory extends WeaponFactory:
  /**
   * Creates a new wand.
   * @return a fresh wand instance
   */
  override def make(): Wand = new Wand
