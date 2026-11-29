package cl.uchile.dcc
package entities.characters

import actions.offensive.Attack
import actions.use.{ConsumePotion, EquipWeapon}
import actions.{Action, Move}
import items.weapons.physical.Sword

/**
 * Knight: physical damage, sword-only
 * @param name assign name on creation
 */
class Knight(name: String = "Knight") extends AbstractCharacter(name) {

  /**
   * each stat for role
   */
  /** health points */
  var healthPoints: Int = 100
  /** attack points */
  var attackPoints: Int = 25
  /** defense points */
  var defensePoints: Int = 20
  /** unit weight */
  var weight: Int = 50

  /**
   * attackType per role
   */
  override val attackType: String = "Physical"

  /**
   * role name
   */
  val role: String = "Knight"

  /**
   * role attack power
   *  @return
   */
  override def attackPower: Double = attackPoints * 1.5

  /**
   * available actions per role
   */
  override protected val availableActions: List[Action] =
    List(new Attack, new Move, new EquipWeapon, new ConsumePotion)

  /**
   * a knight can equip swords
   * @param sword to equip
   */
  override def equipSword(sword: Sword): Unit =
    setWeapon(sword)

  //initialize action points
  calculateMaxActionPoints()
  rebootActionBar()
}
