package cl.uchile.dcc
package factories.characters

import entities.{Enemy, Entity}

/**
 * Creates enemies.
 * Clients: RandomPartyFactory.
 */
class EnemyFactory extends CharacterFactory:
  /**
   * Creates an unarmed enemy.
   * @param name unique unit name
   * @return a new enemy
   */
  override def make(name: String): Entity = new Enemy(name)
