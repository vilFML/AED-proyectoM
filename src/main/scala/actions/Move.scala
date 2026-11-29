package cl.uchile.dcc
package actions

import controller.{Source, Target}

/**
 * movement concrete class.
 * the target is the destination panel
 */
class Move extends AbstractAction {

  /**
   * has a name
   */
  override protected val name: String = "Move"

  /**
   * dispatch call for move action,
   * the panel validates adjacency and map correctness
   * @param source entity doing
   * @param target destination panel
   */
  override def doAction(source: Source, target: Target): Unit = {
    checkBasics(source, target)
    target.receiveMove(this, source)
  }
}
