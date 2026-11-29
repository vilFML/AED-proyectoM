package cl.uchile.dcc
package items.weapons.physical

 import controller.Source

/**
 * dagger: physical damage, loe weight
 * @param name weapon name
 */
class Dagger(var name: String = "Dagger") extends AbstractPhysicalWeapon {

  /**
   * immutable dagger category
   */
  override val category: String = "Dagger"

  /**
   * placeholder damage
   */
  var damagePoints: Int = 40

  /**
   * has low weight
   */
  protected var weaponWeight: Float = 1.0

  /**
   * asks a rogue to equip this dagger
   * @param source who equips the weapon
   */
  override def equippedBy(source: Source): Unit =
    source.equipDagger(this)
}
