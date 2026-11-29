package cl.uchile.dcc
package turns

import entities.Entity

/**
 * Controls game turn logic
 */
trait TurnScheduler {
  /**
   * add unit
   */
  def addUnit(character: Entity): Unit

  /**
   * remove unit
   */
  def removeUnit(character: Entity): Unit

  /**
   * get if character is currently in its turn
   */
  def isInTurn(character: Entity): Boolean

  /**
   * cantidad de unidades administradas por el scheduler
   * @return número de unidades registradas
   */
  def getTotalManagedCharacters: Int

  /**
   * pide a todas las unidades administradas que recalculen sus puntos máximos de acción
   */
  def calculateAllMaxActionBars(): Unit

  /**
   * restart units action bars
   */
  def rebootActionBars(character: Entity): Unit

  /**
   * increase every action bar by a magnitude
   */
  def increaseActionBars(amount: Float): Unit

  /**
   * signal if a unit completed its action bar
   */
  def notifyCompletedActionBar(character: Entity): Unit

  /**
   * output units with completed action bars
   * ordered by descending surplus
   * @return a list to store order
   */
  def getCompletedActionBarsUnits: List[(String, Float)]

  /**
   * output the unit in turn
   * gives access to the object
   */
  def getInTurnUnit: Option[Entity]

  /**
   * can modify the currently in-turn character
   * returns true if changed character
   */
  def setInTurnUnit(character: Entity): Boolean
}
