package cl.uchile.dcc
package factories.players

import factories.characters.{
  ArcherFactory,
  BlackMageFactory,
  CharacterFactory,
  EnemyFactory,
  KnightFactory,
  RogueFactory,
  WhiteMageFactory
}
import factories.potions.{PotionFactory, RandomPotionFactory}
import player.{ActivePlayer, Player}

import scala.util.Random

/**
 * Creates a randomized party of units and potions.
 * Client: GameController.
 * @param characterFactories factories used to create the party units
 * @param potionFactory factory used to stock the party potions
 * @param minUnits minimum number of units in the party
 * @param maxUnits maximum number of units in the party
 * @param minPotions minimum number of potions in the inventory
 * @param maxPotions maximum number of potions in the inventory
 * @param random source of randomness, injectable for reproducible tests
 */
class RandomPartyFactory(
    characterFactories: List[CharacterFactory],
    potionFactory: PotionFactory,
    minUnits: Int = 1,
    maxUnits: Int = 4,
    minPotions: Int = 0,
    maxPotions: Int = 3,
    random: Random = new Random()
) extends PlayerFactory:
  require(characterFactories.nonEmpty, "At least one character factory is required")
  require(minUnits >= 1, "minUnits must be at least 1")
  require(minUnits <= maxUnits, "minUnits must not exceed maxUnits")
  require(minPotions >= 0, "minPotions must be non-negative")
  require(minPotions <= maxPotions, "minPotions must not exceed maxPotions")

  /**
   * Creates a party with a random number of units and potions.
   * Unit names include their position so they stay unique inside the party.
   * @param name player display name
   * @return the created player
   */
  override def make(name: String): Player =
    val player = new ActivePlayer(name)
    val unitCount = minUnits + random.nextInt(maxUnits - minUnits + 1)
    var unitIndex = 0
    while unitIndex < unitCount do
      val characterFactory = characterFactories(random.nextInt(characterFactories.size))
      player.addUnit(characterFactory.make(s"$name unit ${unitIndex + 1}"))
      unitIndex += 1

    val potionCount = minPotions + random.nextInt(maxPotions - minPotions + 1)
    var potionIndex = 0
    while potionIndex < potionCount do
      player.addPotion(potionFactory.make())
      potionIndex += 1

    player

/**
 * Ready-made party factories.
 */
object RandomPartyFactory:
  /**
   * Creates a party with every hero role and random potions.
   * @param random shared source of randomness
   * @return a hero party factory
   */
  def heroes(random: Random = new Random()): RandomPartyFactory =
    new RandomPartyFactory(
      List(
        new KnightFactory,
        new ArcherFactory,
        new RogueFactory,
        new BlackMageFactory,
        new WhiteMageFactory
      ),
      new RandomPotionFactory(random = random),
      random = random
    )

  /**
   * Creates an enemy party with enemy units and random potions.
   * @param random shared source of randomness
   * @return an enemy party factory
   */
  def enemies(random: Random = new Random()): RandomPartyFactory =
    new RandomPartyFactory(
      List(new EnemyFactory),
      new RandomPotionFactory(random = random),
      random = random
    )
