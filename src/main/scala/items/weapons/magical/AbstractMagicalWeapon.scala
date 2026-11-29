package cl.uchile.dcc
package items.weapons.magical

import items.weapons.AbstractWeapon

/**
 * abstract class for magical weapons
 */
abstract class AbstractMagicalWeapon extends AbstractWeapon {
  /**
   * magical damage type
   */
  val damageType: String = "Magical"

  /**
   * a magical weapon can always attack
   */
  override def allowAttack(): Unit = ()

  /**
   * a magical weapon can always cast spells
   */
  override def allowSpell(): Unit = ()
}
