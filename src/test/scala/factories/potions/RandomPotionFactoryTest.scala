package cl.uchile.dcc
package factories.potions

import factories.FixedRandom
import munit.FunSuite

import scala.collection.mutable
import scala.util.Random

class RandomPotionFactoryTest extends FunSuite:
  private val allowedNames =
    List("Health Potion", "Mana Potion", "Defense Potion", "Magic Damage Potion")

  test("RandomPotionFactory cycles through every potion with a fixed random"):
    val factory = new RandomPotionFactory(random = new FixedRandom(List(0, 1, 2, 3)))

    assertEquals(factory.make().name, "Health Potion")
    assertEquals(factory.make().name, "Mana Potion")
    assertEquals(factory.make().name, "Defense Potion")
    assertEquals(factory.make().name, "Magic Damage Potion")

  test("RandomPotionFactory only produces allowed potions and eventually all four"):
    val factory = new RandomPotionFactory(random = new Random(42))
    val seen: mutable.Set[String] = mutable.Set[String]()
    var sample = 0

    while (sample < 100) {
      val potion = factory.make()
      assert(allowedNames.contains(potion.name))
      seen += potion.name
      sample += 1
    }

    assertEquals(seen.size, 4)

  test("RandomPotionFactory rejects an empty factory list"):
    intercept[IllegalArgumentException] {
      new RandomPotionFactory(factories = List(), random = new Random(0))
    }
