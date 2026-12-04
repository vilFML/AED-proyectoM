package cl.uchile.dcc
package player

import entities.Entity
import events.PlayerDefeated
import items.potions.AbstractPotion
import observer.subjects.Subject

import scala.collection.mutable

/**
 * Player trait represents any player
 */
trait Player {
  /**
   * player display name
   */
  def name: String

  /**
   * A player has a mutable set of units
   */
  protected val units: mutable.Set[Entity]

  /**
   * adds a unit and listens for its defeat
   * @param unit unit to add
   */
  def addUnit(unit: Entity): Unit

  /**
   * adds a potion to the player's inventory
   * @param potion potion to add
   */
  def addPotion(potion: AbstractPotion): Unit

  /**
   * current potions in inventory order
   * @return immutable copy of the potions
   */
  def getPotions: List[AbstractPotion]

  /**
   * amount of potions in the inventory
   * @return number of stored potions
   */
  def getPotionsSize: Int

  /**
   * current units, alive or defeated
   * @return immutable copy of the units
   */
  def getUnits: Set[Entity]

  /**
   * a player can get its amount of units
   * @return number of registered units
   */
  def getUnitsSize: Option[Int]

  /**
   * amount of units that are still alive
   * @return alive unit count
   */
  def getAliveUnitsSize: Int

  /**
   * checks if at least one unit is alive
   * @return true when a unit is alive
   */
  def hasAliveUnits: Boolean

  /**
   * publisher that reports when the player is defeated
   */
  def defeatPublisher: Subject[PlayerDefeated]

  /**
   * reacts to a defeated unit
   * @param unit defeated unit
   */
  def onUnitDefeated(unit: Entity): Unit

  /**
   * player can be defeated or not
   * @return True: Defeated
   *         False: In active game
   */
  def getDefeated: Boolean
}
