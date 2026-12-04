package cl.uchile.dcc
package factories.weapons

import items.weapons.physical.Dagger

/**
 * Creates daggers.
 * Clients: RogueFactory.
 */
class DaggerFactory extends WeaponFactory:
  /**
   * Creates a new dagger.
   * @return a fresh dagger instance
   */
  override def make(): Dagger = new Dagger
