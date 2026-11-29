package cl.uchile.dcc
package exceptions.specializations

import exceptions.GameException

/**
 * target does not accept the received action
 * @param message to display
 */
class InvalidTargetException(message: String) extends GameException(message){

}
