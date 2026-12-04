package cl.uchile.dcc
package factories.potions

import items.potions.AbstractPotion

import scala.util.Random

/**
 * Picks one potion factory at random on every call.
 * @param factories potion factories to choose from
 * @param random source of randomness, for tests
 */
class RandomPotionFactory(
    factories: List[PotionFactory] = List(
      new HealthPotionFactory,
      new ManaPotionFactory,
      new DefensePotionFactory,
      new MagicDmgPotionFactory
    ),
    random: Random = new Random()
) extends PotionFactory:
  require(factories.nonEmpty, "At least one potion factory is required")

  /**
   * Creates a potion with a randomly selected factory.
   * @return a fresh potion instance
   */
  override def make(): AbstractPotion =
    factories(random.nextInt(factories.size)).make()
