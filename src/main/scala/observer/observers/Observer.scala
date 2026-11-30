package cl.uchile.dcc
package observer.observers

import observer.subjects.Subject

/**
 * receives notifications published by a subject
 * @tparam T type of the notification
 */
trait Observer[T] {

  /**
   * handles a notification sent by a subject
   * @param subject subject that published the notification
   * @param notification published value
   */
  def update(subject: Subject[T], notification: T): Unit
}
