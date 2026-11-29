package cl.uchile.dcc
package items.potions

import actions.use.ConsumePotion
import controller.{BaseTarget, Source}

/**
 * encapsulates shared potion stats
 * potion is also a DD objective
 */
abstract class AbstractPotion extends Consumable with BaseTarget {
  /**
   * potion name
   */
  var name: String

  /**
   * points for effect
   */
  val points: Int

  /**
   * method for using
   */
  def use(): Unit =
    println(s"$name potion consumed.")

  /**
   * applies the potion effect to the drinker
   * @param source who consumes the potion
   */
  protected def applyTo(source: Source): Unit

  /**
   * a potion receives a consume action and applies its effect
   * @param consume action to receive
   * @param source who consumes the potion
   */
  override def receiveConsumePotion(consume: ConsumePotion, source: Source): Unit = {
    use()
    applyTo(source)
  }
}
