package cl.uchile.dcc
package map

/**
 * General map interface
 */
trait GameMap {
  /**
   * map is a panel matrix
   */
  protected val board: Array[Array[Panel]]

  /**
   * gets a panel from map
   *
   * @param x coordinate
   * @param y coordinate
   * @return panel in position (x,y)
   */
  def getPanel(x: Int, y: Int): Panel
}
