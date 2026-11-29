package cl.uchile.dcc
package actions

import controller.{Source, Target}
import exceptions.specializations.DefeatedUnitException

/**
 * common base for all actions,
 * implements name handling and units alive validation
 */
abstract class AbstractAction extends Action {

  /**
   * has a name
   */
  override protected val name: String

  /**
   * method to deploy name
   */
  override def getActionName: String = name

  /**
   * verify origin and obj are alive
   * @param source unit executing action
   * @param target unit receiving action
   */
  protected def checkBasics(source: Source, target: Target): Unit = {
    if (!source.isAlive)
      throw new DefeatedUnitException(s"${source.name} is defeated and cannot act")

    if(!target.isAlive)
      throw new DefeatedUnitException(s"${target.name} is defeated and cannot receive actions")
  }
}
