package cl.uchile.dcc
package exceptions.specializations

import exceptions.GameException

/**
 * source has no usable weapon for the requested action
 * @param message to display
 */
class MissingWeaponException(message: String) extends GameException(message){

}
