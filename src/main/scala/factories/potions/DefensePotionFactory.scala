package cl.uchile.dcc
package factories.potions

import items.potions.DefensePotion

/**
 * Creates defense potions.
 * Clients: RandomPartyFactory.
 */
class DefensePotionFactory extends PotionFactory:
  /**
   * Creates a new defense potion.
   * @return a fresh defense potion instance
   */
  override def make(): DefensePotion = new DefensePotion
