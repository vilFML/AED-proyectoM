package cl.uchile.dcc
package entities.characters

import actions.offensive.Attack
import actions.use.{ConsumePotion, EquipWeapon}
import actions.{Action, Move}
import items.weapons.physical.Dagger

/**
 * Rogue: Physical damage, dagger-only
 * @param name assign name on creation
 */
class Rogue(name: String = "Rogue") extends AbstractCharacter(name) {

  /**
   * each stat for role
   */
  /** health points */
  var healthPoints: Int = 50
  /** attack points */
  var attackPoints: Int = 35
  /** defenese points */
  var defensePoints: Int = 5
  /** unit weight */
  var weight: Int = 10

  /**
   * attackType per role
   */
  override val attackType: String = "Physical"

  /**
   * role name
   */
  val role: String = "Rogue"

  /**
   * role attack power
   *
   * @return
   */
  override def attackPower: Double = attackPoints * 1.3

  /**
   * available actions per role
   */
  override protected val availableActions: List[Action] =
    List(new Attack, new Move, new EquipWeapon, new ConsumePotion)

  /**
   * a rogue can equip daggers
   * @param dagger to equip
   */
  override def equipDagger(dagger: Dagger): Unit =
    setWeapon(dagger)

  //initialize action points
  calculateMaxActionPoints()
  rebootActionBar()
}
