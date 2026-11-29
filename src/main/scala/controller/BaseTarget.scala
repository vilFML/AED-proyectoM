package cl.uchile.dcc
package controller

import actions.Move
import actions.offensive.{Attack, Meteor, Thunder}
import actions.support.{Cure, Purification}
import actions.use.{ConsumePotion, EquipWeapon}
import exceptions.specializations.InvalidTargetException

/**
 * base implementation for targets that only support a subset of actions.
 * unsupported actions are rejected with an InvalidTargetException
 */
trait BaseTarget extends Target {

  /**
   * every basic target starts alive
   * @return true
   */
  override def isAlive: Boolean = true

  /**
   * receive attacks
   * @param attack received action
   * @param source attacking unit
   */
  override def receiveAttack(attack: Attack, source: Source): Unit =
    reject("Attack")

  /**
   * receive thunder
   * @param thunder action received
   * @param source unit casting
   */
  override def receiveThunder(thunder: Thunder, source: Source): Unit =
    reject("Thunder")

  /**
   * meteor receive
   * @param meteor action received
   * @param source unit casting
   */
  override def receiveMeteor(meteor: Meteor, source: Source): Unit =
    reject("Meteor")

  /**
   * the target does not receive Cure
   * @param cure received action
   * @param source unit casting the cure
   */
  override def receiveCure(cure: Cure, source: Source): Unit =
    reject("Cure")

  /**
   * receive purification
   * @param purification received action
   * @param source unit casting
   */
  override def receivePurification(purification: Purification, source: Source): Unit =
    reject("Purification")

  /**
   * move receiving action
   * @param move action received
   * @param source moving unit
   */
  override def receiveMove(move: Move, source: Source): Unit =
    reject("Move")

  /**
   * receive equip weapon action
   * @param equip action received
   * @param source weapon equipping unit
   */
  override def receiveEquipWeapon(equip: EquipWeapon, source: Source): Unit =
    reject("EquipWeapon")

  /**
   * consume potion receive
   * @param potion receiving action
   * @param source consuming unit
   */
  override def receiveConsumePotion(potion: ConsumePotion, source: Source): Unit =
    reject("ConsumePotion")

  /**
   * rejects an action that this target cannot receive
   * @param actionName name of the rejected action
   */
  private def reject(actionName: String): Nothing =
    throw new InvalidTargetException(s"$name cannot receive $actionName")
}
