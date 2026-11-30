package cl.uchile.dcc
package player.handlers

import events.UnitDefeated
import observer.observers.Observer
import observer.subjects.Subject
import player.Player

/**
 * forwards unit defeat notifications to the owning player
 * @param player owner of the defeated unit
 */
class UnitDefeatedHandler(player: Player) extends Observer[UnitDefeated] {

  /**
   * delegates the defeated unit to its player
   * @param subject subject that published the notification
   * @param notification published value
   */
  override def update(subject: Subject[UnitDefeated], notification: UnitDefeated): Unit =
    player.onUnitDefeated(notification.unit)
}
