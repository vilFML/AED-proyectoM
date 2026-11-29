package cl.uchile.dcc
package actions.use

import actions.AbstractAction

/**
 * base class for actions that use an item
 */
abstract class AbstractUse extends AbstractAction {

  /**
   * has a name
   */
  override val name: String

  /**
   * to deploy action
   * @return the name of the action
   */
  override def getActionName: String =
    name
}
