package cl.uchile.dcc
package items.weapons

import controller.Source
import exceptions.specializations.MissingWeaponException

/**
 * null object for a character with no weapon
 */
class NoWeapon extends Weapon {
  /**
   * no weapon name
   */
  var name: String = "No Weapon"

  /**
   * no category
   */
  override val category: String = "None"

  /**
   * no damage type
   */
  override val damageType: String = "None"

  /**
   * no damage
   */
  var damagePoints: Int = 0

  /**
   * no weight
   * @return 0
   */
  override def getWeight: Float = 0f

  /**
   * no weapon use
   */
  override def use(): Unit =
    println(s"$name has no use.")

  /**
   * equipping no weapon means unequipping the current one
   * @param source who equips the weapon
   */
  override def equippedBy(source: Source): Unit =
    source.unequipWeapon()

  /**
   * no weapon cannot attack
   */
  override def allowAttack(): Unit =
    throw new MissingWeaponException(s"$name cannot attack")

  /**
   * no weapon cannot cast spells
   */
  override def allowSpell(): Unit =
    throw new MissingWeaponException(s"$name cannot cast spells")
}
