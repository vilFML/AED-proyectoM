package cl.uchile.dcc
package entities.characters.magic

import actions.offensive.Attack
import actions.support.{Cure, Purification}
import actions.use.{ConsumePotion, EquipWeapon}
import actions.{Action, Move}
import items.weapons.magical.Wand

/**
 * White mage: Magical unit, wand-only
 * @param name assigned name on creation
 */
class WhiteMage(name: String = "White Mage") extends AbstractMagicCharacter(name) {

  /**
   * every role stat
   */
  /** health points */
  var healthPoints: Int = 75
  /** attack points */
  var attackPoints: Int = 5
  /** defense points */
  var defensePoints: Int = 30
  /** unit weight */
  var weight: Int = 15

  /**
   * has mana points
   */
  override val manaPoints: Int = 100

  /**
   * attackType per role
   */
  override val attackType: String = "Magical"

  /**
   * role name
   */
  val role: String = "White Mage"

  /**
   * role magic power (only heals)
   *
   * @return
   */
  override def healPower: Double = attackPoints * 2.0 + manaPoints * 0.1

  /**
   * available actions per role
   */
  override protected val availableActions: List[Action] =
    List(new Attack, new Cure, new Purification, new Move, new EquipWeapon, new ConsumePotion)

  /**
   * a white mage can equip wands
   * @param wand to equip
   */
  override def equipWand(wand: Wand): Unit =
    setWeapon(wand)

  /**
   * authorizes a cure after paying its mana cost
   * @param cure action to authorize
   */
  override def authorizeCure(cure: Cure): Unit =
    payForSpell(cure.manaCost)

  /**
   * authorizes a purification after paying its mana cost
   * @param purification action to authorize
   */
  override def authorizePurification(purification: Purification): Unit =
    payForSpell(purification.manaCost)

  //initialize action points
  calculateMaxActionPoints()
  rebootActionBar()
}
