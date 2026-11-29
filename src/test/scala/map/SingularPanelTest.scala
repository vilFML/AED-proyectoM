package cl.uchile.dcc
package map

import munit.FunSuite

import scala.compiletime.uninitialized

class SingularPanelTest extends FunSuite {
  var panel: SingularPanel = uninitialized
  var panel2: SingularPanel = uninitialized

  override def beforeEach(context: BeforeEach): Unit ={
    panel = new SingularPanel
    panel2 = new SingularPanel(1,1)

  }

  test("New panel has no units inside."):
    assertEquals(0, panel.getLocalUnits.size)

  test("Newly created panel has x coordinate in 0"):
    assertEquals(panel.x, 0)
  test("Newly created panel has y coordinate in 0"):
    assertEquals(panel.y, 0)

  test("Panel initialization can define a non-0 x coordinate"):
    assertNotEquals(panel2.x, 0)
  test("Panel initialization can define a non-0 y coordinate"):
    assertNotEquals(panel2.y, 0)

  test("Panel in (1.1) is adjacent to panel in (0.0)"):
    assertEquals(true,panel.isAdjacent(panel2))

  test("A panel is not adjacent to itself"):
    assertEquals(false, panel.isAdjacent(panel))

  test("Panel in (2.2) is not adjacent to panel in (0.0)"):
    assertEquals(false, panel.isAdjacent(new SingularPanel(2, 2)))
}
