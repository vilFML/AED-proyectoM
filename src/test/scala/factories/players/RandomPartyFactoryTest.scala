package cl.uchile.dcc
package factories.players

import factories.FixedRandom
import factories.characters.{ArcherFactory, EnemyFactory, KnightFactory}
import factories.potions.RandomPotionFactory
import munit.FunSuite

import scala.util.Random

class RandomPartyFactoryTest extends FunSuite:
  private def twoRoleFactory(random: Random): RandomPartyFactory =
    new RandomPartyFactory(
      List(new KnightFactory, new ArcherFactory),
      new RandomPotionFactory(random = random),
      minUnits = 1,
      maxUnits = 3,
      minPotions = 0,
      maxPotions = 2,
      random = random
    )

  test("RandomPartyFactory keeps units and potions inside the configured bounds"):
    val factory = twoRoleFactory(new Random(7))
    var iteration = 0

    while iteration < 30 do
      val party = factory.make("Party")
      assert(party.getUnits.nonEmpty && party.getUnits.size <= 3)
      assert(party.getPotionsSize >= 0 && party.getPotionsSize <= 2)
      iteration += 1

  test("RandomPartyFactory sets the player name and keeps unit names unique"):
    val party = twoRoleFactory(new Random(11)).make("Party")
    val names = party.getUnits.map(_.name).toList

    assertEquals(party.name, "Party")
    assertEquals(names.distinct.size, names.size)

  test("heroes side contains only armed living heroes"):
    val party = RandomPartyFactory.heroes(new Random(42)).make("Heroes")
    val heroRoles =
      List("Knight(", "Archer(", "Rogue(", "Black Mage(", "White Mage(")
    val armedMaxActionPoints = List(55f, 17.5f, 10.5f, 22.5f, 16.25f)
    val iterator = party.getUnits.iterator

    while iterator.hasNext do
      val unit = iterator.next()
      assert(unit.isAlive)
      assert(armedMaxActionPoints.contains(unit.getMaxActionPoints))
      assert(heroRoles.exists(role => unit.toString.startsWith(role)))

  test("enemies side contains only enemy units"):
    val party = RandomPartyFactory.enemies(new Random(42)).make("Enemies")
    val iterator = party.getUnits.iterator

    while iterator.hasNext do
      val unit = iterator.next()
      assert(unit.isAlive)
      assert(unit.toString.startsWith("Enemy("))
      assertEquals(unit.getMaxActionPoints, 30f)

  test("hero and enemy unit names do not collide"):
    val heroes = RandomPartyFactory.heroes(new Random(5)).make("Heroes")
    val enemies = RandomPartyFactory.enemies(new Random(5)).make("Enemies")
    val names = heroes.getUnits.map(_.name).toList ::: enemies.getUnits.map(_.name).toList

    assertEquals(names.distinct.size, names.size)

  test("the same seed produces the same composition"):
    val first = RandomPartyFactory.heroes(new Random(123)).make("Heroes")
    val second = RandomPartyFactory.heroes(new Random(123)).make("Heroes")

    assertEquals(
      first.getUnits.map(_.toString).toList.sorted,
      second.getUnits.map(_.toString).toList.sorted
    )
    assertEquals(first.getPotions.map(_.name), second.getPotions.map(_.name))

  test("RandomPartyFactory honors fixed random values"):
    val partyRandom = new FixedRandom(List(1, 1, 2, 2))
    val potionRandom = new FixedRandom(List(3, 0))
    val factory = new RandomPartyFactory(
      List(new KnightFactory, new ArcherFactory),
      new RandomPotionFactory(random = potionRandom),
      minUnits = 1,
      maxUnits = 3,
      minPotions = 0,
      maxPotions = 2,
      random = partyRandom
    )

    val party = factory.make("Heroes")

    assertEquals(
      party.getUnits.map(_.toString).toList.sorted,
      List("Archer(Heroes unit 1)", "Knight(Heroes unit 2)")
    )
    assertEquals(
      party.getPotions.map(_.name),
      List("Magic Damage Potion", "Health Potion")
    )

  test("RandomPartyFactory rejects an empty character factory list"):
    intercept[IllegalArgumentException] {
      new RandomPartyFactory(List(), new RandomPotionFactory())
    }

  test("RandomPartyFactory rejects invalid bounds"):
    intercept[IllegalArgumentException] {
      new RandomPartyFactory(List(new EnemyFactory), new RandomPotionFactory(), minUnits = 0)
    }
    intercept[IllegalArgumentException] {
      new RandomPartyFactory(
        List(new EnemyFactory),
        new RandomPotionFactory(),
        minUnits = 3,
        maxUnits = 2
      )
    }
    intercept[IllegalArgumentException] {
      new RandomPartyFactory(List(new EnemyFactory), new RandomPotionFactory(), minPotions = -1)
    }
    intercept[IllegalArgumentException] {
      new RandomPartyFactory(
        List(new EnemyFactory),
        new RandomPotionFactory(),
        minPotions = 3,
        maxPotions = 2
      )
    }
