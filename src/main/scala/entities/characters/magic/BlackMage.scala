package cl.uchile.dcc
package entities.characters.magic

import actions.offensive.{Attack, Meteor, Thunder}
import actions.use.{ConsumePotion, EquipWeapon}
import actions.{Action, Move}
import items.weapons.magical.Rod

/**
 * Black Mage: magical offensive unit, rod-only
 * @param name assigned name on creation
 */
class BlackMage(name: String = "Black Mage") extends AbstractMagicCharacter(name) {

  /**
   * every stat
   */
  /** health points */
  var healthPoints: Int = 75
  /** attack points */
  var attackPoints: Int = 20
  /** defense points */
  var defensePoints: Int = 15
  /** unit weight */
  var weight: Int = 20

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
  val role: String = "Black Mage"

  /**
   * magic power by role, with potion bonus
   * @return magical attack plus bonus
   */
  override def magicPower: Double = attackPoints * 2.0 + manaPoints * 0.1 + magicBonus

  /**
   * available actions per role
   */
  override protected val availableActions: List[Action] =
    List(new Attack, new Thunder, new Meteor, new Move, new EquipWeapon, new ConsumePotion)

  /**
   * a black mage can equip rods
   * @param rod to equip
   */
  override def equipRod(rod: Rod): Unit =
    setWeapon(rod)

  /**
   * authorizes a thunder cast after paying its mana cost
   * @param thunder action to authorize
   */
  override def authorizeThunder(thunder: Thunder): Unit =
    payForSpell(thunder.manaCost)

  /**
   * authorizes a meteor cast after paying its mana cost
   * @param meteor action to authorize
   */
  override def authorizeMeteor(meteor: Meteor): Unit =
    payForSpell(meteor.manaCost)

  //initialize action points
  calculateMaxActionPoints()
  rebootActionBar()
}
