package cl.uchile.dcc
package entities.characters

import actions.offensive.Attack
import actions.use.{ConsumePotion, EquipWeapon}
import actions.{Action, Move}
import items.weapons.physical.Bow

/**
 * archer: physical damage, only bows
 * @param name assigned name on creation
 */
class Archer(name: String = "Archer") extends AbstractCharacter(name) {

  /**
   * each stat for role
   */
  /** health points */
  var healthPoints: Int = 50
  /** attack points */
  var attackPoints: Int = 15
  /** defense points */
  var defensePoints: Int = 5
  /** unit weight */
  var weight: Int = 15

  /**
   * attackType per role
   */
  override val attackType: String = "Physical"

  /**
   * role name
   */
  val role: String = "Archer"

  /**
   * role attack power
   *
   * @return
   */
  override def attackPower: Double = attackPoints * 1.2

  /**
   * available actions per role
   */
  override protected val availableActions: List[Action] =
    List(new Attack, new Move, new EquipWeapon, new ConsumePotion)

  /**
   * an archer can equip bows
   * @param bow to equip
   */
  override def equipBow(bow: Bow): Unit =
    setWeapon(bow)

  //initialize action points
  calculateMaxActionPoints()
  rebootActionBar()
}
