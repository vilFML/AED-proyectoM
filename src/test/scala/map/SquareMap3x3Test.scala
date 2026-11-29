package cl.uchile.dcc
package map

import munit.FunSuite

import scala.compiletime.uninitialized

class SquareMap3x3Test extends FunSuite {
  var testBoard: GameMap = uninitialized

  override def beforeEach(context: BeforeEach): Unit ={
    testBoard = new SquareMap3x3
  }

  test("Panel can output the (0.0) panel"):
    val middlePanel = testBoard.getPanel(0,0)
    assertEquals(middlePanel.x,0)

  test("Panel coordinates match their board position"):
    val panel = testBoard.getPanel(2,1)
    assertEquals(panel.x, 2)
    assertEquals(panel.y, 1)
}
