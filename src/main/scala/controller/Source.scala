package cl.uchile.dcc
package controller

import actions.Action
import actions.offensive.{Attack, Meteor, Thunder}
import actions.support.{Cure, Purification}
import items.weapons.Weapon
import items.weapons.magical.{Rod, Wand}
import items.weapons.physical.{Bow, Dagger, Sword}
import map.Panel

/**
 * interface for action source
 */
trait Source {

  /**
   * delegates action's own method
   * @param action to do
   * @param target action pointed at
   */
  def doAction(action: Action, target: Target): Unit

  /**
   * physical attack power of the source
   * @return attack power as a double
   */
  def attackPower: Double

  /**
   * magical power of the source
   * @return magic power as a double
   */
  def magicPower: Double

  /**
   * healing power of the source
   * @return heal power as a double
   */
  def healPower: Double

  /**
   * for exception handling
   */
  def name: String

  /**
   * gets if source is alive
   * @return true if alive = can do action
   */
  def isAlive: Boolean

  /**
   * source authorizes an attack, according to its equipment
   * @param attack action to authorize
   */
  def authorizeAttack(attack: Attack): Unit

  /**
   * source authorizes a thunder cast, according to its role and mana
   * @param thunder action to authorize
   */
  def authorizeThunder(thunder: Thunder): Unit

  /**
   * source authorizes a meteor cast, according to its role and mana
   * @param meteor action to authorize
   */
  def authorizeMeteor(meteor: Meteor): Unit

  /**
   * source authorizes a cure, according to its role and mana
   * @param cure action to authorize
   */
  def authorizeCure(cure: Cure): Unit

  /**
   * source authorizes a purification, according to its role and mana
   * @param purification action to authorize
   */
  def authorizePurification(purification: Purification): Unit

  /**
   * equips a weapon through the weapon's own dispatch
   * @param weapon to equip
   */
  def equipWeapon(weapon: Weapon): Unit

  /**
   * equips a sword if the role allows it
   * @param sword to equip
   */
  def equipSword(sword: Sword): Unit

  /**
   * equips a bow if the role allows it
   * @param bow to equip
   */
  def equipBow(bow: Bow): Unit

  /**
   * equips a dagger if the role allows it
   * @param dagger to equip
   */
  def equipDagger(dagger: Dagger): Unit

  /**
   * equips a rod if the role allows it
   * @param rod to equip
   */
  def equipRod(rod: Rod): Unit

  /**
   * equips a wand if the role allows it
   * @param wand to equip
   */
  def equipWand(wand: Wand): Unit

  /**
   * removes the current weapon
   */
  def unequipWeapon(): Unit

  /**
   * restores health points
   * @param amount points to restore
   */
  def restoreHealth(amount: Int): Unit

  /**
   * restores spent mana points
   * @param amount points to restore
   */
  def restoreMana(amount: Int): Unit

  /**
   * increases defense points
   * @param amount points to add
   */
  def boostDefense(amount: Int): Unit

  /**
   * increases the magic bonus
   * @param amount points to add
   */
  def boostMagicPower(amount: Double): Unit

  /**
   * panel where source is located
   * @return current panel, None if out-of-bounds
   */
  def position: Option[Panel]

  /**
   * changes panel source to indicated
   * @param panel destination panel
   */
  def moveTo(panel: Panel): Unit
}
