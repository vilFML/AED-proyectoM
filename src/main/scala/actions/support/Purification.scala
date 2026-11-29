package cl.uchile.dcc
package actions.support

import controller.{Source, Target}

/**
 * Action removes debuffs
 */
class Purification extends AbstractSupportAction {

  /**
   * has a name
   */
  override protected val name: String = "Purification"

  /**
   * specific points to heal for purification
   */
  override val baseHeal: Double = 0.0

  /**
   * specific mana cost for purification
   */
  val manaCost: Int = 10

  /**
   * double dispatch call
   * @param source entity doing
   * @param target affected
   */
  override def doAction(source: Source, target: Target): Unit =
    checkBasics(source, target)
    source.authorizePurification(this)
    target.receivePurification(this, source)
}
