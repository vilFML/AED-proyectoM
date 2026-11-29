package cl.uchile.dcc
package actions.use

import controller.{Source, Target}

/**
 * action that equips a weapon on the source
 */
class EquipWeapon extends AbstractUse {

  /**
   * has a name
   */
  override val name: String = "EquipWeapon"

  /**
   * dispatch call for weapon equipping,
   * the target is the weapon to equip
   * @param source entity doing
   * @param target weapon to equip
   */
  override def doAction(source: Source, target: Target): Unit = {
    checkBasics(source, target)
    target.receiveEquipWeapon(this, source)
  }
}
