package cl.uchile.dcc
package factories.players

import player.Player

/**
 * Creates players.
 * Client: GameController.
 */
trait PlayerFactory:
  /**
   * Creates a new player.
   * @param name player display name
   * @return a fresh player
   */
  def make(name: String): Player
