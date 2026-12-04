package cl.uchile.dcc
package factories.characters

import entities.Entity

/**
 * Creates game characters.
 * Clients: RandomPartyFactory.
 */
trait CharacterFactory:
  /**
   * Creates a new character.
   * @param name unique unit name
   * @return a fresh character
   */
  def make(name: String): Entity
