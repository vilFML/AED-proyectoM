package cl.uchile.dcc
package map

import actions.Move
import controller.{BaseTarget, Source}
import entities.Entity
import exceptions.specializations.InvalidMoveException

import scala.collection.mutable

/**
 * map panel interface
 * panel is DD target
 */
trait Panel extends BaseTarget {
  /**
   * x coordinate
   */
  val x: Int

  /**
   * y coordinate
   */
  val y: Int

  /**
   * Coordinates are stored in a (x,y) tuple
   */
  val coords: Array[Int]

  /**
   * Panel has a mutable set of units
   */
  protected val localUnits: mutable.Set[Entity]

  /**
   * panel name for error messages
   * @return name with its coordinates
   */
  override def name: String = s"Panel($x, $y)"

  /**
   * Panel can output the units it contains
   * @return immutable copy of the units inside
   */
  def getLocalUnits: Set[Entity]

  /**
   * adds a unit to the panel
   * @param unit to add
   */
  def addUnit(unit: Entity): Unit

  /**
   * removes a unit from the panel
   * @param unit to remove
   */
  def removeUnit(unit: Entity): Unit

  /**
   * Panel outputs if a given panel is adjacent
   * @return true if adjacent
   */
  def isAdjacent(panel: Panel): Boolean

  /**
   * a panel receives a move action and validates the movement
   * @param move action to receive
   * @param source who moves
   */
  override def receiveMove(move: Move, source: Source): Unit = {
    if (source.position.isEmpty)
      throw new InvalidMoveException(s"${source.name} is not on the map")

    val from: Panel = source.position.get
    if (from.isAdjacent(this) == false)
      throw new InvalidMoveException(
        s"${source.name} cannot move from (${from.x}, ${from.y}) to ($x, $y): panels are not adjacent")

    source.moveTo(this)
  }
}
