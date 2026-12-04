package cl.uchile.dcc
package factories

/**
 * Deterministic random generator for tests.
 * Repeats the given values and reduces each one modulo the requested bound.
 * @param values sequence of values returned by nextInt
 */
class FixedRandom(values: List[Int]) extends scala.util.Random():
  require(values.nonEmpty, "At least one value is required")

  private var index: Int = 0

  /**
   * Returns the next fixed value reduced modulo the bound.
   * @param bound exclusive upper bound
   * @return a deterministic number in the range [0, bound)
   */
  override def nextInt(bound: Int): Int =
    require(bound > 0, "bound must be positive")
    val value = values(index % values.size) % bound
    index += 1
    value
