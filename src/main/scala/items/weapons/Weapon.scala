package cl.uchile.dcc
package items.weapons

import actions.use.EquipWeapon
import controller.{BaseTarget, Source}
import items.Item

/**
 * Interface for weapons
 * is also DD target
 */
trait Weapon extends Item with BaseTarget {
  /**
   * weapon category
   */
  val category: String

  /**
   * damage type
   */
  val damageType: String

  /**
   * attack points
   */
  var damagePoints: Int

  /**
   * indicates the weapon's weight
   * @return number as weight
   */
  def getWeight: Float

  /**
   * asks the source to equip this concrete weapon
   * @param source who equips the weapon
   */
  def equippedBy(source: Source): Unit

  /**
   * checks that the weapon can be used to attack
   */
  def allowAttack(): Unit

  /**
   * checks that the weapon can be used to cast spells
   */
  def allowSpell(): Unit

  /**
   * a weapon receives an equip action and dispatches on its own type
   * @param equip action to receive
   * @param source who equips the weapon
   */
  override def receiveEquipWeapon(equip: EquipWeapon, source: Source): Unit =
    equippedBy(source)
}
