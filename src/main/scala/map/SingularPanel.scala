package cl.uchile.dcc
package map

import entities.Entity

import scala.collection.mutable

/**
 * concrete singular panel
 */
class SingularPanel(inX: Int = 0, inY: Int = 0) extends Panel {
  /**
   * x coordinate
   */
  val x: Int = inX

  /**
   * y coordinate
   */
  val y: Int = inY

  /**
   * stores (x,y) array
   */
  val coords: Array[Int] = Array[Int](x, y)

  /**
   * Panel has units inside
   * starts empty
   */
  protected val localUnits: mutable.Set[Entity] = mutable.Set[Entity]()

  /**
   * Returns a set with the units inside the current panel
   * @return set with units
   */
  override def getLocalUnits: Set[Entity] =
    localUnits.toSet

  /**
   * adds a unit to the panel
   * @param unit to add
   */
  override def addUnit(unit: Entity): Unit =
    localUnits += unit

  /**
   * removes a unit from the panel
   * @param unit to remove
   */
  override def removeUnit(unit: Entity): Unit =
    localUnits -= unit

  /**
   * method to check if panel is adjacent.
   * diagonals count as adjacent, the same panel does not
   * @param panel2 panel to compare
   * @return true if adjacent
   */
  override def isAdjacent(panel2: Panel): Boolean = {
    val dx: Int = (panel2.x - x).abs
    val dy: Int = (panel2.y - y).abs

    if (dx <= 1 && dy <= 1 && !(dx == 0 && dy == 0))
      true
    else
      false
  }
}
