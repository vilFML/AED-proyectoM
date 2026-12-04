package cl.uchile.dcc
package player

import items.potions.{HealthPotion, ManaPotion}
import munit.FunSuite

import scala.compiletime.uninitialized

class ActivePlayerPotionsTest extends FunSuite:
  var player: ActivePlayer = uninitialized

  override def beforeEach(context: BeforeEach): Unit =
    player = new ActivePlayer("Player")

  test("a player starts with an empty potion inventory"):
    assertEquals(player.getPotionsSize, 0)
    assert(player.getPotions.isEmpty)

  test("adding potions grows the inventory"):
    player.addPotion(new HealthPotion)
    player.addPotion(new ManaPotion)

    assertEquals(player.getPotionsSize, 2)
    assertEquals(player.getPotions.map(_.name), List("Health Potion", "Mana Potion"))

  test("getPotions returns an immutable copy"):
    player.addPotion(new HealthPotion)
    val firstSnapshot = player.getPotions

    player.addPotion(new ManaPotion)

    assertEquals(firstSnapshot.size, 1)
    assertEquals(player.getPotions.size, 2)
    assertEquals(player.getPotionsSize, 2)
