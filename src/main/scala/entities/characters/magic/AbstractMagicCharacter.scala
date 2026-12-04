package cl.uchile.dcc
package entities.characters.magic

import entities.characters.AbstractCharacter
import exceptions.specializations.InsufficientManaException

/**
 * magical playable character specialization
 * @param name unit display name
 */
abstract class AbstractMagicCharacter(name: String) extends AbstractCharacter(name) {
  /**
   * has mana points
   */
  val manaPoints: Int

  /**
   * tracks spent mana by character
   */
  private var spentMana: Int = 0

  /**
   * calculates simple difference
   * @return mana surplus
   */
  def currentMana: Int =
    manaPoints - spentMana

  /**
   * check if it has mana to spend
   * @param amount mana points to spend
   * @return true if allowed
   */
  def canSpendMana(amount: Int): Boolean =
    currentMana >= amount

  /**
   * use mana and add to the tracked spent mana
   * @param amount to use
   */
  def spendMana(amount: Int): Unit =
    spentMana += amount

  /**
   * pays the mana cost of a spell.
   * the weapon is checked first, then mana is spent before the target validates the action
   * @param manaCost points to spend
   */
  protected def payForSpell(manaCost: Int): Unit = {
    equippedWeapon.allowSpell()

    if (!canSpendMana(manaCost))
      throw new InsufficientManaException(s"$name needs $manaCost mana to cast this spell")

    spendMana(manaCost)
  }

  /**
   * restores spent mana, never below zero spent mana
   * @param amount points to restore
   */
  override def restoreMana(amount: Int): Unit =
    spentMana = math.max(0, spentMana - amount)

}
