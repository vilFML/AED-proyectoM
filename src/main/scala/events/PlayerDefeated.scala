package cl.uchile.dcc
package events

import player.Player

/**
 * notification published when a player has no living units left
 * @param player defeated player
 */
class PlayerDefeated(val player: Player)
