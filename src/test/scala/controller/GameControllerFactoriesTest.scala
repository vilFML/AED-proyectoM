package cl.uchile.dcc
package controller

import actions.offensive.Attack
import entities.Enemy
import entities.characters.Knight
import factories.players.{PlayerFactory, RandomPartyFactory}
import player.{ActivePlayer, Player}
import munit.FunSuite

import scala.util.Random

/**
 * Player factory stub that always returns the same prebuilt player.
 * @param player player returned by make
 */
class StubPlayerFactory(player: Player) extends PlayerFactory:
  override def make(name: String): Player = player

class GameControllerFactoriesTest extends FunSuite:
  private def stubController(): GameController =
    val heroes = new ActivePlayer("Heroes")
    heroes.addUnit(new Knight("Knight A"))
    val enemies = new ActivePlayer("Enemies")
    enemies.addUnit(new Enemy("Enemy A"))
    new GameController(
      new StubPlayerFactory(heroes),
      new StubPlayerFactory(enemies)
    )

  test("initializeGame registers both players and all units without advancing the turn"):
    val controller = stubController()

    controller.initializeGame()

    assertEquals(controller.getPlayers.map(_.name), List("Heroes", "Enemies"))
    assertEquals(controller.getPlayers.flatMap(_.getUnits).size, 2)
    assertEquals(controller.getCurrentUnit, None)

    controller.advanceTurn()

    assert(controller.getCurrentUnit.nonEmpty)

  test("initializeGame called twice still yields exactly two players"):
    val controller = stubController()

    controller.initializeGame()
    controller.initializeGame()

    assertEquals(controller.getPlayers.size, 2)
    assertEquals(controller.getPlayers.map(_.name), List("Heroes", "Enemies"))

  test("resetGame clears the players created by initializeGame"):
    val controller = stubController()
    controller.initializeGame()

    controller.resetGame()

    assert(controller.getPlayers.isEmpty)
    assertEquals(controller.getCurrentUnit, None)

  test("default random factories let the in-turn unit attack"):
    val controller = new GameController(
      RandomPartyFactory.heroes(new Random(42)),
      RandomPartyFactory.enemies(new Random(42))
    )
    controller.initializeGame()
    controller.advanceTurn()

    assert(controller.getCurrentUnit.nonEmpty)
    val enemyUnit = controller.getPlayers(1).getUnits.iterator.next()
    val result = controller.executeAction(new Attack, enemyUnit)

    assertEquals(result, true)
    assertEquals(controller.isGameOver, false)

  test("new GameController without arguments still works"):
    val controller = new GameController

    assert(controller.getPlayers.isEmpty)
    assertEquals(controller.getCurrentUnit, None)
