package cl.uchile.dcc
package player

import events.PlayerDefeated
import observer.subjects.BaseSubject

/**
 * publisher used by a player to report its own defeat
 */
class PlayerDefeatedPublisher extends BaseSubject[PlayerDefeated]
