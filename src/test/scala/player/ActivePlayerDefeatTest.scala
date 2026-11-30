package cl.uchile.dcc
package player

import entities.Enemy
import entities.characters.Knight
import events.PlayerDefeated
import observer.observers.Observer
import observer.subjects.Subject

import munit.FunSuite

import scala.compiletime.uninitialized

/**
 * records player defeat notifications
 */
class PlayerDefeatRecorder extends Observer[PlayerDefeated] {

  /**
   * notifications received, in arrival order
   */
  var notifications: List[PlayerDefeated] = List[PlayerDefeated]()

  /**
   * stores the received notification
   * @param subject subject that published the notification
   * @param notification published value
   */
  override def update(subject: Subject[PlayerDefeated], notification: PlayerDefeated): Unit =
    notifications = notifications :+ notification
}

class ActivePlayerDefeatTest extends FunSuite {

  var player: ActivePlayer = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized
  var recorder: PlayerDefeatRecorder = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    player = new ActivePlayer("Hero")
    knight = new Knight
    enemy = new Enemy
    recorder = new PlayerDefeatRecorder
    player.defeatPublisher.attach(recorder)
  }

  test("addUnit adds units and ignores duplicates") {
    player.addUnit(knight)
    player.addUnit(knight)

    assertEquals(player.getUnitsSize, Some(1))
    assertEquals(player.getUnits.size, 1)
    assert(player.getUnits.contains(knight))
  }

  test("getAliveUnitsSize counts only living units") {
    player.addUnit(knight)
    player.addUnit(enemy)
    enemy.healthPoints = 0

    assertEquals(player.getAliveUnitsSize, 1)
    assert(player.hasAliveUnits)
  }

  test("a player is not defeated while one unit remains alive") {
    player.addUnit(knight)
    player.addUnit(enemy)
    enemy.healthPoints = 0

    player.onUnitDefeated(enemy)

    assertEquals(player.getDefeated, false)
    assertEquals(recorder.notifications.size, 0)
  }

  test("PlayerDefeated is published only when the last unit falls") {
    player.addUnit(knight)
    player.addUnit(enemy)
    enemy.healthPoints = 0

    player.onUnitDefeated(enemy)
    assertEquals(recorder.notifications.size, 0)

    knight.healthPoints = 0
    player.onUnitDefeated(knight)

    assertEquals(recorder.notifications.size, 1)
    assert(recorder.notifications.head.player eq player)
  }

  test("an empty player publishes no defeat notification") {
    val emptyPlayer = new ActivePlayer("Empty")
    val emptyRecorder = new PlayerDefeatRecorder
    emptyPlayer.defeatPublisher.attach(emptyRecorder)
    val foreignUnit = new Knight

    emptyPlayer.onUnitDefeated(foreignUnit)

    assertEquals(emptyRecorder.notifications.size, 0)
    assertEquals(emptyPlayer.getDefeated, true)
    assertEquals(emptyRecorder.notifications.size, 0)
  }
}
