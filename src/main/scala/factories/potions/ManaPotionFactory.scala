package cl.uchile.dcc
package factories.potions

import items.potions.ManaPotion

/**
 * Creates mana potions.
 * Clients: RandomPartyFactory.
 */
class ManaPotionFactory extends PotionFactory:
  /**
   * Creates a new mana potion.
   * @return a fresh mana potion instance
   */
  override def make(): ManaPotion = new ManaPotion
