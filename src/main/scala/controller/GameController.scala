package cl.uchile.dcc
package controller

import actions.Action
import controller.handlers.PlayerDefeatedHandler
import exceptions.GameException
import entities.Entity
import factories.players.{PlayerFactory, RandomPartyFactory}
import player.Player
import turns.{BaseTurnScheduler, TurnScheduler}

import scala.collection.mutable

/**
 * game controller
 * registers units and players, manages turns, executes actions
 * @param heroesFactory factory that creates the hero party
 * @param enemiesFactory factory that creates the enemy party
 */
class GameController(
    heroesFactory: PlayerFactory = RandomPartyFactory.heroes(),
    enemiesFactory: PlayerFactory = RandomPartyFactory.enemies()
) {
  private var scheduler: TurnScheduler = new BaseTurnScheduler
  private val units: mutable.Map[String, Entity] = mutable.Map()
  private val players: mutable.ListBuffer[Player] = mutable.ListBuffer[Player]()
  private val tickSize: Float = 10f
  private val maxTicks: Int = 10000
  private var gameOver: Boolean = false
  private var winner: Option[Player] = None
  private var lastMessage: String = ""

  /**
   * register new unit
   * @param unit unit to register, name has to be unique
   */
  def registerUnit(unit: Entity): Unit = {
    units(unit.name) = unit
    scheduler.addUnit(unit)
  }

  /**
   * register a player and listen for its defeat
   * duplicate players are ignored
   * @param player player to register
   */
  def registerPlayer(player: Player): Unit = {
    if (!players.contains(player)) {
      players += player
      player.defeatPublisher.attach(new PlayerDefeatedHandler(this))
    }
  }

  /**
   * starts a new game and builds both parties with the configured factories.
   * players are registered first, then every created unit.
   * the turn is not advanced here.
   */
  def initializeGame(): Unit = {
    resetGame()
    val heroes = heroesFactory.make("Heroes")
    val enemies = enemiesFactory.make("Enemies")
    registerPlayer(heroes)
    registerPlayer(enemies)

    val heroUnits = heroes.getUnits.iterator
    while (heroUnits.hasNext) {
      registerUnit(heroUnits.next())
    }

    val enemyUnits = enemies.getUnits.iterator
    while (enemyUnits.hasNext) {
      registerUnit(enemyUnits.next())
    }
  }

  /**
   * registered players in registration order
   * @return immutable copy of the players
   */
  def getPlayers: List[Player] = players.toList

  /**
   * current playing unit
   * @return in-turn unit, None if no unit playing
   */
  def getCurrentUnit: Option[Entity] = scheduler.getInTurnUnit

  /**
   * next turn until any unit completes action bar
   * does nothing when the game is over
   */
  def advanceTurn(): Unit = {
    if (!gameOver) {
      var ready = scheduler.getCompletedActionBarsUnits
      var ticks = 0
      while (ready.isEmpty && units.nonEmpty && ticks < maxTicks) {
        scheduler.increaseActionBars(tickSize)
        ready = scheduler.getCompletedActionBarsUnits
        ticks += 1
      }
      if (ready.nonEmpty) {
        val next = units(ready.head._1)    // higher surplus first
        scheduler.setInTurnUnit(next)
        next.setCurrentActionPoints(0f)    // bar starts empty
        next.updateActionBarCompletedStatus(false)
      }
    }
  }

  /**
   * available unit actions
   * @param unit unit checked
   * @return available actions
   */
  def getAvailableActions(unit: Entity): List[Action] =
    unit.getAvailableActions

  /**
   * in-turn unit executes action
   * rejects actions once the game is over
   * @param action to execute
   * @param target pointed at
   * @return true if action executed correctly
   */
  def executeAction(action: Action, target: Target): Boolean = {
    if (gameOver) {
      lastMessage = "The game is over, no more actions are allowed"
      println(lastMessage)
      false
    }
    else {
      val source = getCurrentUnit.getOrElse(
        throw new IllegalStateException("No unit in turn"))
      try {
        source.doAction(action, target)
        if (!gameOver) {
          lastMessage = s"${action.getActionName} executed"
          println(lastMessage)
        }
        true
      }
      catch {
        case e: GameException =>
          lastMessage = s"Action failed: ${e.getMessage}"
          println(lastMessage)
          false
      }
    }
  }

  /**
   * ends the game when a registered player is defeated
   * @param player defeated player
   */
  def onPlayerDefeated(player: Player): Unit = {
    if (!gameOver && players.contains(player)) {
      gameOver = true
      winner = findOpponent(player)
      if (winner.nonEmpty)
        lastMessage = s"Game over: ${winner.get.name} wins, ${player.name} defeated"
      else
        lastMessage = s"Game over: ${player.name} defeated"
      println(lastMessage)
    }
  }

  /**
   * first registered player different from the defeated one
   * @param defeated defeated player
   * @return the opponent, None when there is no other player
   */
  private def findOpponent(defeated: Player): Option[Player] = {
    var opponent: Option[Player] = None
    var index = 0
    while (index < players.length && opponent.isEmpty) {
      val candidate = players(index)
      if (candidate != defeated)
        opponent = Some(candidate)
      index += 1
    }
    opponent
  }

  /**
   * true when a player has been defeated
   */
  def isGameOver: Boolean = gameOver

  /**
   * winning player, if the game is over
   */
  def getWinner: Option[Player] = winner

  /**
   * last message produced by the controller
   */
  def getLastMessage: String = lastMessage

  /**
   * starts new game,
   * cleans units, players and turns
   */
  def resetGame(): Unit = {
    scheduler = new BaseTurnScheduler
    units.clear()
    players.clear()
    gameOver = false
    winner = None
    lastMessage = ""
  }
}
