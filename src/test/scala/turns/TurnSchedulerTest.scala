package cl.uchile.dcc
package turns

import entities.characters.Knight
import entities.characters.magic.{BlackMage, WhiteMage}

import munit.FunSuite

import scala.compiletime.uninitialized

class TurnSchedulerTest extends FunSuite {  
  private var scheduler: TurnScheduler = uninitialized
  private var character: WhiteMage = uninitialized
  private var secondUnit: BlackMage = uninitialized
  private var thirdUnit: Knight = uninitialized
  
  override def beforeEach(context: BeforeEach): Unit = {
    scheduler = new BaseTurnScheduler
    character = new WhiteMage("Moon")
    secondUnit = new BlackMage("Andromeda")
    thirdUnit = new Knight("Thrall")
  }

  test("new turnScheduler has no units") {
    assertEquals(scheduler.getTotalManagedCharacters, 0)
  }

  test("turn scheduler can add units") {
    scheduler.addUnit(character)
    assertEquals(scheduler.getTotalManagedCharacters, 1)
  }

  test("isInTurn is true for an added character") {
    scheduler.setInTurnUnit(character)
    assertEquals(scheduler.isInTurn(character), true)
  }

  test("isInTurn is false for a character that was never added") {
    assertEquals(scheduler.isInTurn(character), false)
  }

  test("removed character is no longer in turn") {
    scheduler.setInTurnUnit(character)
    assertEquals(scheduler.isInTurn(character), true)
    scheduler.setInTurnUnit(secondUnit)
    assertEquals(scheduler.isInTurn(character), false)
  }

  test("Turnscheduler asks every character to calculate its max action points."){
    scheduler.addUnit(character)
    scheduler.addUnit(secondUnit)

    val pj1MaxActionPoints: Float = character.getMaxActionPoints
    val secondUnitMaxActionPoints: Float = secondUnit.getMaxActionPoints

    assertEquals(pj1MaxActionPoints, 15f)
    assertEquals(secondUnitMaxActionPoints, 20f)

    scheduler.calculateAllMaxActionBars()
  }

  test("TurnScheduler increases every character action point by 20"):
    scheduler.addUnit(character)
    scheduler.addUnit(secondUnit)

    scheduler.increaseActionBars(20f)

    assertEquals(character.getCurrentActionPoints, 35f)
    assertEquals(secondUnit.getCurrentActionPoints, 40f)

  test("Turn scheduler considers there is no character in turn, returns None."):
    assertEquals(scheduler.getInTurnUnit, None)

  test("Turn scheduler changes character in turn."):
    assertEquals(scheduler.setInTurnUnit(character),true)

  test("Turn scheduler doesnt change the in-turn character if already in turn."):
    assertEquals(scheduler.setInTurnUnit(character), true)
    assertEquals(scheduler.setInTurnUnit(character), false)

  test("When theres no action bar completed, turn scheduler gets an empty list"):
    val resultList = scheduler.getCompletedActionBarsUnits
    assert(resultList.isEmpty)

  test("List empty if theres no characters with completed action bar."):
    scheduler.addUnit(character)

    val result: List[(String, Float)] =
      scheduler.getCompletedActionBarsUnits

    assert(result.isEmpty)

  test("Character with completed action bar appears in completed action bar list"):
    character.updateActionBarCompletedStatus(true)
    scheduler.addUnit(character)

    val result = scheduler.getCompletedActionBarsUnits

    assertEquals(result.length, 1)
    assertEquals(result.head._1, "Moon")


  test("Only units with completed action bars appear in completed action bar list"):
    character.updateActionBarCompletedStatus(true)

    scheduler.addUnit(character)
    scheduler.addUnit(secondUnit)

    val result = scheduler.getCompletedActionBarsUnits

    assertEquals(result.length, 1)
    assertEquals(result.head._1, "Moon")


  test("Completed ActionBar list is ordered by AP remaining"):
    character.updateActionBarCompletedStatus(true)
    secondUnit.updateActionBarCompletedStatus(true)
    thirdUnit.updateActionBarCompletedStatus(true)

    character.setCurrentActionPoints(30f)
    secondUnit.setCurrentActionPoints(90f)
    thirdUnit.setCurrentActionPoints(50f)

    scheduler.addUnit(character)
    scheduler.addUnit(secondUnit)
    scheduler.addUnit(thirdUnit)

    val resultList = scheduler.getCompletedActionBarsUnits
    val names = resultList.map(_._1)
    val remainingAPs = resultList.map(_._2)

    assertEquals(names, List("Andromeda", "Thrall", "Moon"))
    assertEquals(remainingAPs, List(90f, 50f, 30f))

  test("removing a unit decreases the managed count") {
    scheduler.addUnit(character)
    scheduler.removeUnit(character)
    assertEquals(scheduler.getTotalManagedCharacters, 0)
  }

  test("increasing a bar to its maximum marks it completed") {
    scheduler.addUnit(character)
    scheduler.increaseActionBars(15f)
    assertEquals(character.isActionBarCompleted, true)
  }
}
