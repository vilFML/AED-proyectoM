package cl.uchile.dcc
package player

import entities.Entity
import events.PlayerDefeated
import observer.subjects.Subject
import player.handlers.UnitDefeatedHandler

import scala.collection.mutable

/**
 * an in-game player
 * @param name player display name
 */
class ActivePlayer(val name: String = "Player") extends Player {

  /**
   * Starts with an empty mutable set of units
   */
  override protected val units: mutable.Set[Entity] = mutable.Set[Entity]()

  /**
   * publisher that reports when the player is defeated
   */
  override val defeatPublisher: Subject[PlayerDefeated] = new PlayerDefeatedPublisher

  /**
   * adds a unit and attaches a handler for its defeat
   * duplicate units are ignored
   * @param unit unit to add
   */
  override def addUnit(unit: Entity): Unit = {
    if (!units.contains(unit)) {
      units += unit
      unit.defeatPublisher.attach(new UnitDefeatedHandler(this))
    }
  }

  /**
   * current units, alive or defeated
   * @return immutable copy of the units
   */
  override def getUnits: Set[Entity] = units.toSet

  /**
   * a player can get its amount of units
   * @return number of registered units
   */
  override def getUnitsSize: Option[Int] = {
    Some(units.size)
  }

  /**
   * amount of units that are still alive
   * @return alive unit count
   */
  override def getAliveUnitsSize: Int = {
    var alive = 0
    val iterator = units.iterator
    while (iterator.hasNext) {
      if (iterator.next().isAlive)
        alive += 1
    }
    alive
  }

  /**
   * checks if at least one unit is alive
   * @return true when a unit is alive
   */
  override def hasAliveUnits: Boolean =
    getAliveUnitsSize > 0

  /**
   * publishes the player defeat when the last owned unit falls
   * @param unit defeated unit
   */
  override def onUnitDefeated(unit: Entity): Unit = {
    if (units.contains(unit) && !hasAliveUnits)
      defeatPublisher.notifyObservers(new PlayerDefeated(this))
  }

  /**
   * communicate defeat to player
   *  @return True: Defeated
   *         False: In active game
   */
  override def getDefeated: Boolean = {
    var res = false
    if (!hasAliveUnits) {
      println("Player defeated.")
      res = true
    }
    else{
      println("Player in-game.")
    }
    res
  }

}
