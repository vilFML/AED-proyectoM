package cl.uchile.dcc
package turns

import entities.Entity

import scala.collection.mutable

/**
 * concrece implementation of turn scheduler
 * keeps every units registerd and in-turn unit
 */
class BaseTurnScheduler extends TurnScheduler {

  /**
   * Stores pjs names with its reference, starts empty
   */
  private val managedCharacters: mutable.Map[String, Entity] = mutable.Map[String, Entity]()

  /**
   * stores the unique character in turn
   * starts with no character
   */
  private var currentlyInTurnCharacter: Option[Entity] = None
  
  /**
   * add unit to set
   */
  override def addUnit(character: Entity): Unit = {
    val nameToAdd: String = character.name

    managedCharacters(nameToAdd) = character                                     //stores reference to character
  }

  /**
   * remove unit from set
   */
  override def removeUnit(character: Entity): Unit = {
    val nameToRemove: String = character.name
    
    managedCharacters -= nameToRemove
  }

  /**
   * get if character is currently in its turn
   * @param character the character to check
   * @return true if it is in turn
   */
  def isInTurn(character: Entity): Boolean = {
    var res: Boolean = false

    if currentlyInTurnCharacter.isEmpty then                                    //no char in-turn
      res = false

    else
      if currentlyInTurnCharacter.get.name == character.name then               //in turn char's name is the same
        res = true
      else                                                                      //not same name
        res = false

    res
  }

  /**
   * amount of units managed
   * @return amount of registered units
   */
  override def getTotalManagedCharacters: Int = {
    managedCharacters.size
  }

  /**
   * asks every unit to recalculate their max action points
   */
  override def calculateAllMaxActionBars(): Unit = {
    for character <- managedCharacters.values do character.calculateMaxActionPoints()
  }

  /**
   * restart units action bars
   */
  override def rebootActionBars(character: Entity): Unit =
    character.rebootActionBar()

  /**
   * increases every unit action bar, marks completed
   * @param amount amount to increase
   */
  override def increaseActionBars(amount: Float): Unit =
    for (character <- managedCharacters.values) {
      character.increaseActionPoints(amount)
      if (character.getCurrentActionPoints >= character.getMaxActionPoints)
        character.updateActionBarCompletedStatus(true)
    }

  /**
   * notifies if unit completed action bar
   * @param character unit to notify
   */
  override def notifyCompletedActionBar(character: Entity): Unit = {
    if (character.isActionBarCompleted){
      println(s"${character.toString} completed its action bar.")
    }

    }

  /**
   * output the unit in turn
   */
  override def getInTurnUnit: Option[Entity] = {
    var returnChar: Option[Entity] = None                                       //asumes no char is in turn
    if (currentlyInTurnCharacter.isEmpty) {
      println("There is no character currently in turn.")
    }
    else{                                                                       //if there is a in-turn character
      returnChar = currentlyInTurnCharacter                                     //return the object
      println(s"Currently in-turn character: ${returnChar.toString}")           //print the character in turn
    }

    returnChar
  }

  /**
   * change character currently in turn
   * @param character
   * @return true if changed
   */
  override def setInTurnUnit(character: Entity): Boolean = {
    var res: Boolean = false

    if (isInTurn(character)){                                                   //if character is already in turn, do nothing
      println(s"Character ${character.toString} is already in turn.")
    }
    else{                                                                       //else: change in-turn character
      println(s"Character ${character.toString} is now in turn.")
      currentlyInTurnCharacter = Some(character)
      res = true
    }

    res
  }

  /**
   * check which character's action bar are completed
   *  @return a list to store order
   */
  override def getCompletedActionBarsUnits: List[(String, Float)] =
    // 1. get (name, surplus) of completed action charcts
    val completedSurplus: mutable.ListBuffer[(String, Float)] =
      mutable.ListBuffer.empty[(String, Float)]

    for character <- managedCharacters.values do
      if character.isActionBarCompleted then                                           //check completed action bar per charact
        completedSurplus += ((character.name, character.getCurrentActionPoints))              //add to list

    // 2. Order by AP surplus
    val ordered: List[(String, Float)] =
      completedSurplus.toList.sortBy(_._2).reverse

    // 3. Print the result
    if ordered.isEmpty then
      println("No character has completed its action bar.")                     //print if theres no completed action bar
    else
      println("Characters with completed action bar (by remaining AP):")
      for (name, ap) <- ordered do
        println(s"  $name — $ap AP")                                            //print character with AP, 1 per line

    ordered
}
