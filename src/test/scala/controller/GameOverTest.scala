package cl.uchile.dcc
package controller

import actions.offensive.Attack
import entities.Enemy
import entities.characters.Knight
import items.weapons.physical.Sword
import player.ActivePlayer

import munit.FunSuite

import scala.compiletime.uninitialized

class GameOverTest extends FunSuite {

  var controller: GameController = uninitialized
  var playerA: ActivePlayer = uninitialized
  var playerB: ActivePlayer = uninitialized
  var knight: Knight = uninitialized
  var enemy: Enemy = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    controller = new GameController
    playerA = new ActivePlayer("Player A")
    playerB = new ActivePlayer("Player B")
    knight = new Knight
    enemy = new Enemy
    knight.equipWeapon(new Sword)
    playerA.addUnit(knight)
    playerB.addUnit(enemy)
    controller.registerPlayer(playerA)
    controller.registerPlayer(playerB)
    controller.registerUnit(knight)
    controller.advanceTurn()
  }

  test("the game is not over after a non-lethal action") {
    val result = controller.executeAction(new Attack, enemy)

    assertEquals(result, true)
    assertEquals(enemy.healthPoints, 63)
    assertEquals(controller.isGameOver, false)
    assertEquals(controller.getWinner, None)
    assertEquals(controller.getLastMessage, "Attack executed")
  }

  test("the game is not over while the player group still has a live unit") {
    val secondEnemy = new Enemy("Second Enemy")
    playerB.addUnit(secondEnemy)
    enemy.healthPoints = 10

    controller.executeAction(new Attack, enemy)

    assertEquals(enemy.isAlive, false)
    assertEquals(playerB.hasAliveUnits, true)
    assertEquals(controller.isGameOver, false)
    assertEquals(controller.getWinner, None)
  }

  test("the game ends with the correct winner when the last unit falls") {
    enemy.healthPoints = 10

    val result = controller.executeAction(new Attack, enemy)

    assertEquals(result, true)
    assertEquals(controller.isGameOver, true)
    assertEquals(controller.getWinner.map(player => player.name), Some("Player A"))
    assertEquals(controller.getLastMessage, "Game over: Player A wins, Player B defeated")
  }

  test("the game-over message differs from normal and failure messages") {
    controller.executeAction(new Attack, enemy)
    val normalMessage = controller.getLastMessage

    controller.executeAction(new Attack, new Sword)
    val failureMessage = controller.getLastMessage

    enemy.healthPoints = 10
    controller.executeAction(new Attack, enemy)
    val gameOverMessage = controller.getLastMessage

    assert(normalMessage != failureMessage)
    assert(gameOverMessage != normalMessage)
    assert(gameOverMessage != failureMessage)
    assert(gameOverMessage.startsWith("Game over:"))
  }

  test("actions after game over return false and are rejected") {
    enemy.healthPoints = 10
    controller.executeAction(new Attack, enemy)
    val gameOverMessage = controller.getLastMessage
    val healthAfterGameOver = enemy.healthPoints

    val result = controller.executeAction(new Attack, enemy)

    assertEquals(result, false)
    assertEquals(enemy.healthPoints, healthAfterGameOver)
    assertEquals(controller.getLastMessage, "The game is over, no more actions are allowed")
    assert(controller.getLastMessage != gameOverMessage)
  }

  test("advanceTurn does nothing after game over") {
    enemy.healthPoints = 10
    controller.executeAction(new Attack, enemy)
    val currentBefore = controller.getCurrentUnit

    controller.advanceTurn()

    assertEquals(controller.getCurrentUnit, currentBefore)
  }

  test("resetGame clears players, game-over state and winner") {
    enemy.healthPoints = 10
    controller.executeAction(new Attack, enemy)
    assert(controller.isGameOver)

    controller.resetGame()

    assertEquals(controller.isGameOver, false)
    assertEquals(controller.getWinner, None)
    assertEquals(controller.getLastMessage, "")
    assertEquals(controller.getCurrentUnit, None)

    controller.onPlayerDefeated(playerB)
    assertEquals(controller.isGameOver, false)
    assertEquals(controller.getWinner, None)
  }

  test("a player not registered with the controller is ignored") {
    val outsider = new ActivePlayer("Outsider")

    controller.onPlayerDefeated(outsider)

    assertEquals(controller.isGameOver, false)
    assertEquals(controller.getWinner, None)
    assertEquals(controller.getLastMessage, "")
  }
}
