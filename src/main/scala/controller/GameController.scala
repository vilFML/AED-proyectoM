package cl.uchile.dcc
package controller

import actions.Action
import exceptions.GameException
import entities.Entity
import turns.{BaseTurnScheduler, TurnScheduler}

import scala.collection.mutable

/**
 * game controller
 * registers units, manages turns, executes actions
 */
class GameController {
  private var scheduler: TurnScheduler = new BaseTurnScheduler
  private val units: mutable.Map[String, Entity] = mutable.Map()
  private val tickSize: Float = 10f
  private val maxTicks: Int = 10000

  /**
   * register new unit
   * @param unit unit to register, name has to be unique
   */
  def registerUnit(unit: Entity): Unit = {
    units(unit.name) = unit
    scheduler.addUnit(unit)
  }

  /**
   * current playing unit
   * @return in-turn unit, None if no unit playing
   */
  def getCurrentUnit: Option[Entity] = scheduler.getInTurnUnit

  /**
   * next turn until any unit completes action bar
   */
  def advanceTurn(): Unit = {
    var ready = scheduler.getCompletedActionBarsUnits
    var ticks = 0
    while (ready.isEmpty && units.nonEmpty && ticks < maxTicks) {
      scheduler.increaseActionBars(tickSize)
      ready = scheduler.getCompletedActionBarsUnits
      ticks += 1
    }
    if (ready.nonEmpty) {
      val next = units(ready.head._1)    // higher surplus first
      scheduler.setInTurnUnit(next)
      next.setCurrentActionPoints(0f)    // bar starts empty
      next.updateActionBarCompletedStatus(false)
    }
  }

  /**
   * available unit actions
   * @param unit unit checked
   * @return available actions
   */
  def getAvailableActions(unit: Entity): List[Action] =
    unit.getAvailableActions

  /**
   * in-turn unit executes action
   * @param action to execute
   * @param target pointed at
   * @return true if action executed correctly
   */
  def executeAction(action: Action, target: Target): Boolean = {
    val source = getCurrentUnit.getOrElse(
      throw new IllegalStateException("No unit in turn"))
    try
      source.doAction(action, target)
      true
    catch
      case e: GameException =>
        println(s"Action failed: ${e.getMessage}")
        false
    }

  /**
   * starts new game,
   * cleans units and turns
   */
  def resetGame(): Unit =
    scheduler = new BaseTurnScheduler
    units.clear()
}


