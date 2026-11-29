package cl.uchile.dcc
package turns

import entities.Entity

/**
 * Controls game turn logic
 */
trait TurnScheduler {
  /**
   * adds a unit to the scheduler
   * @param character unit to add
   */
  def addUnit(character: Entity): Unit

  /**
   * removes a unit from the scheduler
   * @param character unit to remove
   */
  def removeUnit(character: Entity): Unit

  /**
   * checks if a character is currently in its turn
   * @param character unit to check
   * @return true when the unit is in turn
   */
  def isInTurn(character: Entity): Boolean

  /**
   * number of units managed by the scheduler
   * @return number of registered units
   */
  def getTotalManagedCharacters: Int

  /**
   * asks every managed unit to recalculate its maximum action points
   */
  def calculateAllMaxActionBars(): Unit

  /**
   * restarts a unit action bar
   * @param character unit whose bar is restarted
   */
  def rebootActionBars(character: Entity): Unit

  /**
   * increases every action bar by a magnitude
   * @param amount action points to add
   */
  def increaseActionBars(amount: Float): Unit

  /**
   * signals if a unit completed its action bar
   * @param character unit to notify
   */
  def notifyCompletedActionBar(character: Entity): Unit

  /**
   * output units with completed action bars
   * ordered by descending surplus
   * @return a list to store order
   */
  def getCompletedActionBarsUnits: List[(String, Float)]

  /**
   * outputs the unit in turn
   * @return the in-turn unit, or None when no unit is in turn
   */
  def getInTurnUnit: Option[Entity]

  /**
   * changes the currently in-turn character
   * @param character new in-turn unit
   * @return true when the in-turn unit changes
   */
  def setInTurnUnit(character: Entity): Boolean
}
