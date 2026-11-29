package cl.uchile.dcc
package entities.characters.magicChars

import entities.characters.AbstractCharacter

/**
 * sub-specialization of playable character
 */
abstract class AbstractMagicCharacter(name: String) extends AbstractCharacter(name) {
  /**
   * has mana points
   */
  val manaPoints: Int

  /**
   * tracks spent mana by pj
   */
  private var spentMana: Int = 0

  /**
   * calculates simple difference
   * @return mana surplus
   */
  def currentMana: Int =
    manaPoints - spentMana

  /**
   * check if they have mana to spend
   * @param amount mana points to spend
   * @return true if allowed
   */
  override def canSpendMana(amount: Int): Boolean =
    currentMana >= amount

  /**
   * use mana and add to the tracked spent mana
   * @param amount to use
   */
  override def spendMana(amount: Int): Unit =
    spentMana += amount

}
