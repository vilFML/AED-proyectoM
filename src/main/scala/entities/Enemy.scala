package cl.uchile.dcc
package entities

import actions.offensive.Attack
import actions.support.{Cure, Purification}
import actions.{Action, Move}
import controller.Source
import entities.characters.AbstractCharacter
import exceptions.specializations.InvalidTargetException


/**
 * class for enemy units
 * @param name enemy display name
 */
class Enemy(name: String = "Enemy") extends AbstractCharacter(name) {

  /**
   *  starts with 100 health points
   */
  var healthPoints: Int = 100

  /**
   * default attack points: 1
   */
  var attackPoints: Int = 1

  /**
   *  defense points default to 20
   */
  var defensePoints: Int = 20

  /**
   * enemies fixed weight
   */
  var weight: Int = 30

  /**
   * custom role for enemies
   */
  val role: String = "Enemy"

  /**
   * enemy attack type
   */
  override val attackType: String = "Physical"
  
  /**
   * is always hostile
   */
  private val isHostile: Boolean = true
  
  /**
   * every enemy is hostile
   */
  override def getHostility: Boolean =
    isHostile

  /**
   * enemies actions:
   * only attack and move
   */
  override protected val availableActions: List[Action] =
    List(new Attack, new Move)

  /**
   * enemies can attack without a weapon
   * @param attack action to authorize
   */
  override def authorizeAttack(attack: Attack): Unit = ()

  /**
   * enemies cannot receive cure
   * @param cure action to receive
   * @param source who casts it
   */
  override def receiveCure(cure: Cure, source: Source): Unit =
    throw new InvalidTargetException(s"$name is an enemy and cannot receive Cure")

  /**
   * purification has no effect beyond validating the target
   * @param purification action to receive
   * @param source who casts it
   */
  override def receivePurification(purification: Purification, source: Source): Unit = ()

  /**
   * initialize action points
   */
  calculateMaxActionPoints()
  rebootActionBar()

}

