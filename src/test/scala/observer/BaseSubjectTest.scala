package cl.uchile.dcc
package observer

import observer.observers.Observer
import observer.subjects.{BaseSubject, Subject}

import munit.FunSuite

import scala.compiletime.uninitialized

/**
 * records every notification received by a subject
 * @tparam T type of the notification
 */
class RecordingObserver[T] extends Observer[T] {

  /**
   * notifications received, in arrival order
   */
  var notifications: List[T] = List[T]()

  /**
   * subjects that sent the notifications
   */
  var subjects: List[Subject[T]] = List[Subject[T]]()

  /**
   * stores the received notification
   * @param subject subject that published the notification
   * @param notification published value
   */
  override def update(subject: Subject[T], notification: T): Unit = {
    subjects = subjects :+ subject
    notifications = notifications :+ notification
  }
}

/**
 * concrete subject used to exercise the base behavior
 * @tparam T type of the notification
 */
class TestSubject[T] extends BaseSubject[T]

class BaseSubjectTest extends FunSuite {

  var subject: TestSubject[String] = uninitialized
  var first: RecordingObserver[String] = uninitialized
  var second: RecordingObserver[String] = uninitialized

  override def beforeEach(context: BeforeEach): Unit = {
    subject = new TestSubject[String]
    first = new RecordingObserver[String]
    second = new RecordingObserver[String]
  }

  test("attach registers an observer and notify delivers the notification") {
    subject.attach(first)

    subject.notifyObservers("hello")

    assertEquals(first.notifications, List("hello"))
    assertEquals(first.subjects, List(subject))
  }

  test("detach removes an observer from future notifications") {
    subject.attach(first)
    subject.attach(second)

    subject.detach(first)
    subject.notifyObservers("after detach")

    assertEquals(first.notifications, List[String]())
    assertEquals(second.notifications, List("after detach"))
  }

  test("observers are notified in insertion order") {
    subject.attach(first)
    subject.attach(second)

    subject.notifyObservers("ordered")

    assertEquals(first.notifications, List("ordered"))
    assertEquals(second.notifications, List("ordered"))
    assertEquals(first.subjects, List(subject))
    assertEquals(second.subjects, List(subject))
  }

  test("attaching the same observer twice has no effect") {
    subject.attach(first)
    subject.attach(first)

    subject.notifyObservers("once")

    assertEquals(first.notifications, List("once"))
  }
}
