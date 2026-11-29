package cl.uchile.dcc
package items.weapons.magical

import controller.Source

/**
 * rod: magical weapon, medium weight
 * @param name weapon name on creation
 */
class Rod(var name: String = "Rod") extends AbstractMagicalWeapon {

  /**
   * immutable rod category
   */
  override val category: String = "Rod"

  /**
   * placeholder damage
   */
  var damagePoints: Int = 30

  /**
   * has medium weight
   */
  protected var weaponWeight: Float = 5.0

  /**
   * asks a black mage to equip this rod
   * @param source who equips the weapon
   */
  override def equippedBy(source: Source): Unit =
    source.equipRod(this)
}
