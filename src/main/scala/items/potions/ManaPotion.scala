package cl.uchile.dcc
package items.potions

import controller.Source

/**
 * Mana potion restores 10 mana points
 */
class ManaPotion extends AbstractPotion{

  /**
   * potion name
   */
  var name: String = "Mana Potion"

  /**
   * mana points to restore
   */
  override val points: Int = 10

  /**
   * restoring action
   */
  override def use(): Unit =
    println(s"$name consumed. Restored $points mana points.")

  /**
   * restores spent mana to the drinker
   * @param source who consumes the potion
   */
  override protected def applyTo(source: Source): Unit =
    source.restoreMana(points)
}
