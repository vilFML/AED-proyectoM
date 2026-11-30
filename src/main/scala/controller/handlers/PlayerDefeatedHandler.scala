package cl.uchile.dcc
package controller.handlers

import controller.GameController
import events.PlayerDefeated
import observer.observers.Observer
import observer.subjects.Subject

/**
 * forwards player defeat notifications to the game controller
 * @param controller controller that owns the game
 */
class PlayerDefeatedHandler(controller: GameController) extends Observer[PlayerDefeated] {

  /**
   * delegates the defeated player to the controller
   * @param subject subject that published the notification
   * @param notification published value
   */
  override def update(subject: Subject[PlayerDefeated], notification: PlayerDefeated): Unit =
    controller.onPlayerDefeated(notification.player)
}
