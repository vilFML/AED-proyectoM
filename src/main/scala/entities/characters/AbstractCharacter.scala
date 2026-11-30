package cl.uchile.dcc
package entities.characters

import actions.offensive.{Attack, Meteor, Thunder}
import actions.support.{Cure, Purification}
import actions.Action
import controller.{AbstractSource, BaseTarget, Source}
import entities.{Entity, UnitDefeatedPublisher}
import events.UnitDefeated
import exceptions.specializations.{InvalidActionException, InvalidTargetException, InvalidWeaponException}
import items.weapons.{NoWeapon, Weapon}
import items.weapons.magical.{Rod, Wand}
import items.weapons.physical.{Bow, Dagger, Sword}
import map.Panel

/**
 * shared game unit behavior
 * groups stats, action bars, equipment and action reception
 * @param name unit display name
 */
abstract class AbstractCharacter(val name: String) extends AbstractSource with BaseTarget with Entity {

  /**
   * text representation
   * role and name
   * @return role(name)
   */
  override def toString: String = s"$role($name)"

  /**
   * unit weight
   */
  protected var weight: Int

  /**
   * hostility base
   * enemies override
   */
  private val isHostile: Boolean = false

  /**
   * unit role
   */
  val role: String

  /**
   * attack type given by role
   */
  val attackType: String

  /**
   * equipped weapon
   * starts no weapon
   */
  protected var equippedWeapon: Weapon = new NoWeapon

  /**
   * potion magic bonus
   */
  protected var magicBonus: Double = 0.0

  /**
   * maximum action points, recalculated from weight
   */
  private var maxActionPoints: Float = 100

  /**
   * actual action points, start full
   */
  private var currentActionPoints: Float = maxActionPoints

  /**
   * 
   * gets if action bar is completed
   */
  private var actionBarCompleted: Boolean = false

  /**
   * calculates max action points as the sum of unit and weapon weight
   */
  override def calculateMaxActionPoints(): Unit =
    maxActionPoints = getWeight + 0.5f * equippedWeapon.getWeight

  /**
   * stores a new weapon and recalculates the max action points
   * @param weapon to store
   */
  protected def setWeapon(weapon: Weapon): Unit = {
    equippedWeapon = weapon
    calculateMaxActionPoints()
  }

  /**
   * getter for the stored max action points
   *
   * @return a float with the character's max action points
   */
  override def getMaxActionPoints: Float = maxActionPoints

  /**
   * replaces current action points
   * @param amount new value
   */
  override def setCurrentActionPoints(amount: Float): Unit = {
    currentActionPoints = amount //replaces the variable
  }

  /**
   * current action points
   * @return current action bar
   */
  override def getCurrentActionPoints: Float =
    currentActionPoints

  /**
   * unit base hostility, enemies override
   * @return false for playable chars
   */
  override def getHostility: Boolean =
    this.isHostile

  /**
   * unit's weight
   * @return weight number as float
   */
  override def getWeight: Float =
    this.weight.toFloat

  /**
   * restarts action bar to max
   * marks it as incomplete
   */
  override def rebootActionBar(): Unit = {
    currentActionPoints = maxActionPoints //replaces the current action point with the max
    actionBarCompleted = false
  }

  /**
   * adds to the current action points
   * @param amount to add
   */
  override def increaseActionPoints(amount: Float): Unit =
    currentActionPoints += amount //sums the amount to increase

  /**
   * gets if action bar is completed
   * @return true if completed
   */
  override def isActionBarCompleted: Boolean = {
    var res: Boolean = false

    if (actionBarCompleted) //checks for completedActionBar state
      res = true

    res
  }

  /**
   * updates bar completion status
   * @param newStatus new state
   * @return true if state changes
   */
  override def updateActionBarCompletedStatus(newStatus: Boolean): Boolean = {

    if actionBarCompleted == newStatus then
      println(s"Completed action bar status already $newStatus")
      false

    else
      actionBarCompleted = newStatus
      println(s"Completed ActionBar status updated to $newStatus")
      true

  }

  /**
   * base getters, role overrides
   *
   * @return respective point
   */
  override def attackPower: Double = attackPoints.toDouble

  /**
   * base magic power, includes potion's bonus
   * @return sum of attack points and bonus
   */
  override def magicPower: Double = attackPoints.toDouble + magicBonus

  /**
   * curation power base
   * @return 0 for non-healer
   */
  override def healPower: Double = 0.0

  /**
   * store role's actions
   */
  protected val availableActions: List[Action]

  /**
   * unit executable actions
   * @return available actions
   */
  override def getAvailableActions: List[Action] = availableActions

  /**
   * publisher that reports when the unit is defeated
   */
  override val defeatPublisher: UnitDefeatedPublisher = new UnitDefeatedPublisher

  /**
   * character receives damage
   * notifies the defeat publisher only on the alive to defeated transition
   * @param raw dmg to process
   */
  protected def applyDamage(raw: Double): Unit = {
    val wasAlive = isAlive
    val dmg = math.max(0.0, raw - defensePoints).toInt
    healthPoints = math.max(0, healthPoints - dmg)
    if (wasAlive && !isAlive)
      defeatPublisher.notifyObservers(new UnitDefeated(this))
  }

  /**
   * unit receives physical attack
   * @param attack received action
   * @param source attacking unit
   */
  override def receiveAttack(attack: Attack, source: Source): Unit =
    applyDamage(attack.basePower + source.attackPower)

  /**
   * unit receives a Thunder
   * @param thunder action received
   * @param source unit casting the spell
   */
  override def receiveThunder(thunder: Thunder, source: Source): Unit =
    applyDamage(thunder.basePower + source.magicPower)

  /**
   * unit receives a Meteor
   * @param meteor action received
   * @param source unit casting the spell
   */
  override def receiveMeteor(meteor: Meteor, source: Source): Unit =
    applyDamage(meteor.basePower + source.magicPower)

  /**
   * unit receives heal
   * @param cure action received
   * @param source unit casting the spell
   */
  override def receiveCure(cure: Cure, source: Source): Unit =
    healthPoints += (cure.baseHeal + source.healPower).toInt

  /**
   * Only enemies can receive Purification
   * @param p action received
   * @param source unit casting
   */
  override def receivePurification(p: Purification, source: Source): Unit =
    throw new InvalidTargetException(s"$name is not an enemy")

  /**
   * position in map
   * starts outside
   */
  private var currentPosition: Option[Panel] = None

  /**
   * checks if the unit is alive
   * @return true when health points are positive
   */
  override def isAlive: Boolean = {
    if healthPoints > 0 then true
    else
      false
  }

  /**
   * source authorizes a physical attack with its current weapon
   * @param attack action to authorize
   */
  override def authorizeAttack(attack: Attack): Unit =
    equippedWeapon.allowAttack()

  /**
   * non-magical characters cannot cast thunder
   * @param thunder action to authorize
   */
  override def authorizeThunder(thunder: Thunder): Unit =
    throw new InvalidActionException(s"$name cannot cast Thunder")

  /**
   * non-magical characters cannot cast meteor
   * @param meteor action to authorize
   */
  override def authorizeMeteor(meteor: Meteor): Unit =
    throw new InvalidActionException(s"$name cannot cast Meteor")

  /**
   * non-magical characters cannot cast cure
   * @param cure action to authorize
   */
  override def authorizeCure(cure: Cure): Unit =
    throw new InvalidActionException(s"$name cannot cast Cure")

  /**
   * non-magical characters cannot cast purification
   * @param purification action to authorize
   */
  override def authorizePurification(purification: Purification): Unit =
    throw new InvalidActionException(s"$name cannot cast Purification")

  /**
   * equips a weapon through double dispatch on the weapon type
   * @param weapon to equip
   */
  override def equipWeapon(weapon: Weapon): Unit =
    weapon.equippedBy(this)

  /**
   * default sword equipment, rejected by roles that cannot use swords
   * @param sword to equip
   */
  override def equipSword(sword: Sword): Unit =
    throw new InvalidWeaponException(s"$name cannot equip ${sword.name}.")

  /**
   * default bow equipment, rejected by roles that cannot use bows
   * @param bow to equip
   */
  override def equipBow(bow: Bow): Unit =
    throw new InvalidWeaponException(s"$name cannot equip ${bow.name}.")

  /**
   * default dagger equipment, rejected by roles that cannot use daggers
   * @param dagger to equip
   */
  override def equipDagger(dagger: Dagger): Unit =
    throw new InvalidWeaponException(s"$name cannot equip ${dagger.name}.")

  /**
   * default rod equipment, rejected by roles that cannot use rods
   * @param rod to equip
   */
  override def equipRod(rod: Rod): Unit =
    throw new InvalidWeaponException(s"$name cannot equip ${rod.name}.")

  /**
   * default wand equipment, rejected by roles that cannot use wands
   * @param wand to equip
   */
  override def equipWand(wand: Wand): Unit =
    throw new InvalidWeaponException(s"$name cannot equip ${wand.name}.")

  /**
   * removes the current weapon and recalculates the max action points
   */
  override def unequipWeapon(): Unit =
    setWeapon(new NoWeapon)

  /**
   * restores health points
   * @param amount points to restore
   */
  override def restoreHealth(amount: Int): Unit =
    healthPoints += amount

  /**
   * non-magical characters have no mana to restore
   * @param amount points to restore
   */
  override def restoreMana(amount: Int): Unit = ()

  /**
   * increases defense points
   * @param amount points to add
   */
  override def boostDefense(amount: Int): Unit =
    defensePoints += amount

  /**
   * increases the magic bonus
   * @param amount points to add
   */
  override def boostMagicPower(amount: Double): Unit =
    magicBonus += amount

  /**
   * where is the character
   * @return the panel
   */
  override def position: Option[Panel] = currentPosition

  /**
   * change panel of current position, updating both panels
   * @param panel to move to
   */
  override def moveTo(panel: Panel): Unit = {
    if (currentPosition.nonEmpty)
      currentPosition.get.removeUnit(this)

    panel.addUnit(this)
    currentPosition = Some(panel)
  }
}
