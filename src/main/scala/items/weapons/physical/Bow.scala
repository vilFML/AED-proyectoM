package cl.uchile.dcc
package items.weapons.physical

import controller.Source

/**
 * bow: physical damage, medium weight
 * @param name wewapon name
 */
class Bow(var name: String = "Bow") extends AbstractPhysicalWeapon {
  /**
   * immutable bow category
   */
  override val category: String = "Bow"

  /**
   * placeholder damage
   */
  var damagePoints = 20

  /**
   * has medium weight
   */
  protected var weaponWeight: Float = 5.0

  /**
   * asks an archer to equip this bow
   * @param source who equips the weapon
   */
  override def equippedBy(source: Source): Unit =
    source.equipBow(this)
}
