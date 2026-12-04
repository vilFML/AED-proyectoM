package cl.uchile.dcc
package factories.potions

import items.potions.HealthPotion

/**
 * Creates health potions.
 * Clients: RandomPartyFactory.
 */
class HealthPotionFactory extends PotionFactory:
  /**
   * Creates a new health potion.
   * @return a fresh health potion instance
   */
  override def make(): HealthPotion = new HealthPotion
