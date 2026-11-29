package cl.uchile.dcc
package items

/**
 * Object interface of usable items
 */
trait Item {

  /**
   * object name
   */
  var name: String

  /**
   * object effect
   */
  def use(): Unit
}
