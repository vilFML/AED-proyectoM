package cl.uchile.dcc
package items.weapons.physical

import exceptions.specializations.MissingWeaponException
import items.weapons.AbstractWeapon

/**
 * Specialization of physical damage weapons
 */
abstract class AbstractPhysicalWeapon extends AbstractWeapon {
  /**
   * physical damage type
   */
  val damageType: String = "Physical"

  /**
   * a physical weapon can always attack
   */
  override def allowAttack(): Unit = ()

  /**
   * a physical weapon cannot cast spells
   */
  override def allowSpell(): Unit =
    throw new MissingWeaponException(s"$name is not a magical weapon")
}
