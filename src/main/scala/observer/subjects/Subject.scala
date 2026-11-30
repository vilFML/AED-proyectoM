package cl.uchile.dcc
package observer.subjects

import observer.observers.Observer

/**
 * source of notifications for a group of observers
 * @tparam T type of the notification
 */
trait Subject[T] {

  /**
   * adds an observer to the notification group
   * @param observer observer to attach
   */
  def attach(observer: Observer[T]): Unit

  /**
   * removes an observer from the notification group
   * @param observer observer to detach
   */
  def detach(observer: Observer[T]): Unit

  /**
   * sends a notification to every attached observer
   * @param notification value to deliver
   */
  def notifyObservers(notification: T): Unit
}
