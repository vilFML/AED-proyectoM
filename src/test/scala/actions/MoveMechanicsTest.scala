package cl.uchile.dcc
package actions

import entities.characters.Knight
import exceptions.specializations.{DefeatedUnitException, InvalidMoveException}
import map.SingularPanel

import munit.FunSuite

import scala.compiletime.uninitialized

class MoveMechanicsTest extends FunSuite {

  var knight: Knight = uninitialized
  var origin: SingularPanel = uninitialized
  var adjacent: SingularPanel = uninitialized
  var far: SingularPanel = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight()
    origin = new SingularPanel(0, 0)
    adjacent = new SingularPanel(1, 1)
    far = new SingularPanel(2, 2)
  }

  test("a unit can move to an adjacent panel and updates both panels") {
    knight.moveTo(origin)

    knight.doAction(new Move, adjacent)

    assert(knight.position.contains(adjacent))
    assertEquals(origin.getLocalUnits.size, 0)
    assert(adjacent.getLocalUnits.contains(knight))
  }

  test("a unit cannot move to a non adjacent panel") {
    knight.moveTo(origin)

    intercept[InvalidMoveException] {
      knight.doAction(new Move, far)
    }

    assert(knight.position.contains(origin))
  }

  test("a unit outside the map cannot move") {
    intercept[InvalidMoveException] {
      knight.doAction(new Move, adjacent)
    }
  }

  test("moving to the same panel is not adjacent") {
    knight.moveTo(origin)

    intercept[InvalidMoveException] {
      knight.doAction(new Move, origin)
    }
  }

  test("moving twice removes the unit from the previous panel") {
    knight.moveTo(origin)
    knight.doAction(new Move, adjacent)
    knight.doAction(new Move, far)

    assertEquals(origin.getLocalUnits.size, 0)
    assert(adjacent.getLocalUnits.isEmpty)
    assert(far.getLocalUnits.contains(knight))
    assert(knight.position.contains(far))
  }

  test("a defeated unit cannot move") {
    knight.healthPoints = 0
    knight.moveTo(origin)

    intercept[DefeatedUnitException] {
      knight.doAction(new Move, adjacent)
    }
  }
}
