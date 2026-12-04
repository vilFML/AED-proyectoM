package cl.uchile.dcc
package factories.potions

import items.potions.MagicDmgPotion

/**
 * Creates magic damage potions.
 * Clients: RandomPartyFactory.
 */
class MagicDmgPotionFactory extends PotionFactory:
  /**
   * Creates a new magic damage potion.
   * @return a fresh magic damage potion instance
   */
  override def make(): MagicDmgPotion = new MagicDmgPotion
