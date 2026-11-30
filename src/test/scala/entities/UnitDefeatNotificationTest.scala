package cl.uchile.dcc
package entities

import actions.offensive.Attack
import entities.characters.Knight
import events.UnitDefeated
import exceptions.specializations.DefeatedUnitException
import items.weapons.physical.Sword
import observer.observers.Observer
import observer.subjects.Subject

import munit.FunSuite

import scala.compiletime.uninitialized

/**
 * records unit defeat notifications
 */
class UnitDefeatRecorder extends Observer[UnitDefeated] {

  /**
   * notifications received, in arrival order
   */
  var notifications: List[UnitDefeated] = List[UnitDefeated]()

  /**
   * stores the received notification
   * @param subject subject that published the notification
   * @param notification published value
   */
  override def update(subject: Subject[UnitDefeated], notification: UnitDefeated): Unit =
    notifications = notifications :+ notification
}

class UnitDefeatNotificationTest extends FunSuite {

  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized
  var recorder: UnitDefeatRecorder = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight
    enemy = new Enemy
    recorder = new UnitDefeatRecorder
    knight.equipWeapon(new Sword)
    enemy.defeatPublisher.attach(recorder)
  }

  test("a lethal attack notifies the defeat publisher exactly once") {
    enemy.healthPoints = 10

    knight.doAction(new Attack, enemy)

    assertEquals(enemy.isAlive, false)
    assertEquals(recorder.notifications.size, 1)
    assert(recorder.notifications.head.unit eq enemy)

    intercept[DefeatedUnitException] {
      knight.doAction(new Attack, enemy)
    }
    assertEquals(recorder.notifications.size, 1)
  }

  test("a non-lethal attack does not notify the defeat publisher") {
    knight.doAction(new Attack, enemy)

    assertEquals(enemy.healthPoints, 63)
    assertEquals(enemy.isAlive, true)
    assertEquals(recorder.notifications.size, 0)
  }
}
