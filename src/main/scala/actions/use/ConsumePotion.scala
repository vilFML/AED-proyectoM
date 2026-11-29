package cl.uchile.dcc
package actions.use

import controller.{Source, Target}

/**
 * action that consumes a potion on the source
 */
class ConsumePotion extends AbstractUse {

  /**
   * has a name
   */
  override val name: String = "Consume Potion"

  /**
   * dispatch call,
   * the target is the potion to consume
   * @param source entity doing
   * @param target potion to consume
   */
  override def doAction(source: Source, target: Target): Unit = {
    checkBasics(source, target)
    target.receiveConsumePotion(this, source)
  }
}
