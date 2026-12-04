package cl.uchile.dcc
package factories.potions

import items.potions.AbstractPotion

/**
 * Creates potions.
 * Clients: RandomPartyFactory.
 */
trait PotionFactory:
  /**
   * Creates a new potion.
   * @return a fresh potion instance
   */
  def make(): AbstractPotion
