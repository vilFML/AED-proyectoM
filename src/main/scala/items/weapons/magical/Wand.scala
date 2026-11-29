package cl.uchile.dcc
package items.weapons.magical

import controller.Source

/**
 * Wand: Magical weapon, low weight
 * @param name weapon name on creation
 */
class Wand(var name: String = "Wand") extends AbstractMagicalWeapon {

  /**
   * immutable wand category
   */
  override val category: String = "Wand"

  /**
   * placeholder damage
   */
  var damagePoints: Int = 40

  /**
   * has low weight
   */
  protected var weaponWeight: Float = 2.5

  /**
   * asks a white mage to equip this wand
   * @param source who equips the weapon
   */
  override def equippedBy(source: Source): Unit =
    source.equipWand(this)
}
