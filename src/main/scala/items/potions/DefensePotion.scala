package cl.uchile.dcc
package items.potions

import controller.Source

/**
 * defense potion,
 * increases defense by 10 points
 */
class DefensePotion extends AbstractPotion{
  /**
   * potion name
   */
  var name: String = "Defense Potion"

  /**
   * 10 defense points
   */
  override val points: Int = 10

  /**
   * action use
   */
  override def use(): Unit =
    println(s"$name consumed. Gained $points of defense. ")

  /**
   * increases defense points of the drinker
   * @param source who consumes the potion
   */
  override protected def applyTo(source: Source): Unit =
    source.boostDefense(points)

}
