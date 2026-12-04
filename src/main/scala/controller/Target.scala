package cl.uchile.dcc
package controller

import actions.Move
import actions.offensive.{Attack, Meteor, Thunder}
import actions.support.{Cure, Purification}
import actions.use.{ConsumePotion, EquipWeapon}

/**
 * interface for targeted in double dispatch
 * each method invokes the action's own method
 * and give the source
 */
trait Target {

  /**
   * target can receive attack
   * @param attack action to receive
   * @param source character receiving the action
   */
  def receiveAttack(attack: Attack, source: Source): Unit

  /**
   * can receive thunder cast
   * @param thunder action to receive
   * @param source character receiving the action
   */
  def receiveThunder(thunder: Thunder, source: Source): Unit

  /**
   * can receive meteor cast
   * @param meteor action to receive
   * @param source character receiving the action
   */
  def receiveMeteor(meteor: Meteor, source: Source): Unit

  /**
   * can receive cure
   * @param cure action to receive
   * @param source character receiving the action
   */
  def receiveCure(cure: Cure, source: Source): Unit

  /**
   * can receive purification
   * @param purification action to receive
   * @param source character receiving the action
   */
  def receivePurification(purification: Purification, source: Source): Unit

  /**
   * receives move action
   * @param move action to receive
   * @param source character receiving the action
   */
  def receiveMove(move: Move, source: Source): Unit

  /**
   * receive weapon switch
   * @param equip action to receive
   * @param source character receiving the action
   */
  def receiveEquipWeapon(equip: EquipWeapon, source: Source): Unit

  /**
   * receive potion consume
   * @param potion action to receive
   * @param source character receiving the action
   */
  def receiveConsumePotion(potion: ConsumePotion, source: Source): Unit

  /**
   * for exception handling
   */
  def name: String

  /**
   * validates alive status
   * @return true if alive, false if not alive
   */
  def isAlive: Boolean
}
