package cl.uchile.dcc
package observer.subjects

import observer.observers.Observer

import scala.collection.mutable

/**
 * base subject implementation
 * keeps observers in insertion order and ignores duplicates
 * @tparam T type of the notification
 */
class BaseSubject[T] protected () extends Subject[T] {

  /**
   * attached observers, ordered by attachment time
   */
  private val observers: mutable.LinkedHashSet[Observer[T]] =
    mutable.LinkedHashSet[Observer[T]]()

  /**
   * adds an observer to the notification group
   * @param observer observer to attach
   */
  override def attach(observer: Observer[T]): Unit =
    observers += observer

  /**
   * removes an observer from the notification group
   * @param observer observer to detach
   */
  override def detach(observer: Observer[T]): Unit =
    observers -= observer

  /**
   * sends a notification to every attached observer in insertion order
   * @param notification value to deliver
   */
  override def notifyObservers(notification: T): Unit = {
    val iterator = observers.iterator
    while (iterator.hasNext) {
      iterator.next().update(this, notification)
    }
  }
}
