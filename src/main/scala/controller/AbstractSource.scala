package cl.uchile.dcc
package controller

import actions.Action

/**
 * for double dispatch:
 * encapsulates logic for action sources, invoking action call
 */
abstract class AbstractSource extends Source {
  /**
   * delegates the action to respective action method for DD
   * @param action action to execute
   * @param target unit objective
   */
  override def doAction(action: Action, target: Target): Unit =
    action.doAction(this, target)
}