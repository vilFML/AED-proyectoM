package cl.uchile.dcc
package items.weapons.physical

import controller.Source

/**
 * Sword: Physical damage, high weight
 * @param name weapon name
 */
class Sword(var name: String = "Sword") extends AbstractPhysicalWeapon{
  
  /**
   * immutable sword category
   */
  override val category: String = "Sword"

  /**
   * placeholder damage
   */
  var damagePoints: Int = 30

  /**
   * has high weight
   */
  protected var weaponWeight: Float = 10.0

  /**
   * asks a knight to equip this sword
   * @param source who equips the weapon
   */
  override def equippedBy(source: Source): Unit =
    source.equipSword(this)
}
