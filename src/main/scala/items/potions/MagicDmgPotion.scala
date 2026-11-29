package cl.uchile.dcc
package items.potions

import controller.Source

/**
 * magic damage potion
 * increases 10 damage points
 */
class MagicDmgPotion extends AbstractPotion{

  /**
   * potion name
   */
  var name: String = "Magic Damage Potion"

  /**
   * points to gain
   */
  override val points: Int = 10

  /**
   * method for using
   */
  override def use(): Unit =
    println(s"$name consumed. Increased $points of magic damage.")

  /**
   * increases the magic bonus of the drinker
   * @param source who consumes the potion
   */
  override protected def applyTo(source: Source): Unit =
    source.boostMagicPower(points.toDouble)
}
