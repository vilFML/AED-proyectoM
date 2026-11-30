package cl.uchile.dcc
package entities

import actions.Action
import controller.{Source, Target}
import events.UnitDefeated
import observer.subjects.Subject

/**
 * Game unit interface
 * represents every game unit
 */

trait Entity extends Source with Target{
  /**
   * has a name
   */
  def name: String

  /**
   * has health points
   */
  var healthPoints: Int

  /**
   * has attack points
   */
  var attackPoints: Int

  /**
   * has defense points
   */
  var defensePoints: Int
  
  /**
   * can be hostile
   */
  def getHostility: Boolean

  /**
   * outputs its weight
   * @return float as weight
   */
  def getWeight: Float

  /**
   * calculates the maximum action points for the unit
   */
  def calculateMaxActionPoints(): Unit

  /**
   * outputs its max action points stored
   * @return a float with the character's max action points
   */
  def getMaxActionPoints: Float

  /**
   * character outputs its current action points stored
   * @return float as the action points
   */
  def getCurrentActionPoints: Float

  /**
   * person can modify its own action points
   * @param amount is the new action points value
   */
  def setCurrentActionPoints(amount: Float): Unit

  /**
   * character can refill its action bar
   */
  def rebootActionBar(): Unit

  /**
   * add an amount to the current action points
   */
  def increaseActionPoints(amount: Float): Unit

  /**
   * communicates if the character completed its action bar
   * @return true if its bar is completed
   */
  def isActionBarCompleted: Boolean

  /**
   * updates the tracked status of action bar completion
   * @param newStatus the new status
   * @return true if changed, false if not modified
   */
  def updateActionBarCompletedStatus(newStatus: Boolean): Boolean

  /**
   * Actions the unit can execute
   * @return available actions
   */
  def getAvailableActions: List[Action]

  /**
   * publisher that reports when the unit is defeated
   */
  def defeatPublisher: Subject[UnitDefeated]
}
