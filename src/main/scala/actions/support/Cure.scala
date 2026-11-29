package cl.uchile.dcc
package actions.support

import controller.{Source, Target}

/**
 * Heal action
 */
class Cure extends AbstractSupportAction {

  /**
   * has a name
   */
  override protected val name: String = "Cure"

  /**
   * specific heal for cure
   */
  override val baseHeal: Double = 30.0

  /**
   * specific mana cost for cure
   */
  val manaCost: Int = 10

  /**
   * double dispatch call
   * @param source entity doing
   * @param target affected
   */
  override def doAction(source: Source, target: Target): Unit =
    checkBasics(source, target)
    source.authorizeCure(this)
    target.receiveCure(this, source)
}
