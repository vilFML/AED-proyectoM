package cl.uchile.dcc
package items.potions

import controller.Source

/**
 * Health portion restores 10 points of health
 */
class HealthPotion extends AbstractPotion {
  /**
   * potion name
   */
  var name: String = "Health Potion"

  /**
   * points to heal
   */
  override val points: Int = 10

  /**
   * use method
   */
  override def use(): Unit =
    println(s"$name consumed. Restored $points health points.")

  /**
   * restores health points to the drinker
   * @param source who consumes the potion
   */
  override protected def applyTo(source: Source): Unit =
    source.restoreHealth(points)

}
