package cl.uchile.dcc
package entities

import events.UnitDefeated
import observer.subjects.BaseSubject

/**
 * publisher used by every unit to report its own defeat
 */
class UnitDefeatedPublisher extends BaseSubject[UnitDefeated]
