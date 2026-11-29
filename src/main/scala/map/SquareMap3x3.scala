package cl.uchile.dcc
package map

/**
 * square map, 3x3 panels
 */
class SquareMap3x3 extends GameMap {

  /**
   * creating a 3by3 board with coordinates from 0 to 2
   *
   * y\x |0|1|2
   *   0 |0|1|2
   *   1 |0|1|2
   *   2 |0|1|2
   */
  protected val board: Array[Array[Panel]] = Array.ofDim[Panel](3, 3)
  private var i: Int = 0
  while (i < 3) {
    var j: Int = 0
    while (j < 3) {
      board(i)(j) = new SingularPanel(i, j)
      j += 1
    }
    i += 1
  }

  /**
   * method to access a panel
   * @param x coordinate
   * @param y coordinate
   * @return panel in (x,y) position
   */
  def getPanel(x: Int, y: Int): Panel = board(x)(y)
}
