package cl.uchile.dcc
package exceptions.specializations

import exceptions.GameException

/**
 * source cannot execute the requested action
 * @param message to display
 */
class InvalidActionException(message: String) extends GameException(message) {

}
