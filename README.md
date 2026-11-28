# Final Fantasy Tactics Clone

This project is a 2D RPG turn-based game engine implemented in Scala. Provides character management, turn scheduling, combat mechanics, and map navigation. The engine is designed around Object-Oriented Programming (OOP).

## Paradigms used

The engine has been designed with:

* **Object-Oriented Programming (OOP):** Inheritance, traits, and abstract classes to define common behavior.
* **Double Dispatch:** Used in the combat and interaction system with `Source` and `Target` traits, resolving actions dynamically based on the types of action and entities involved.
* **Exception Handling:** State management for health, mana, and equipment.

## Core Components

### 1. Entities (`persons.characters`, `persons.Enemy`)

Entities: main actors of the game, divided into friendly Playable Characters and hostile Enemies.

* **Physical Roles:** `Knight` (Swords), `Archer` (Bows), `Rogue` (Daggers).
* **Magical Roles:** `BlackMage` (Rods, offensive magic), `WhiteMage` (Wands, support magic).
* **Enemies:** Hostile units that can move and attack.

### 2. Actions (`actions`)

Actions represent everything an entity can do during its turn.

* **Offensive:** `Attack` (Physical), `Thunder`, `Meteor` (Magical).
* **Support:** `Cure` (Healing), `Purification` (Debuff removal).
* **Utility:** `EquipWeapon`, `ConsumePotion`, `Move`.

### 3. Items (`items`)

* **Weapons:** Split into Magical (`Rod`, `Wand`) and Physical (`Sword`, `Bow`, `Dagger`). Weapons dictate attack types, damage, and impact an entity's action speed via their weight.
* **Potions:** Consumables that grant temporary or permanent stat boosts (`HealthPotion`, `ManaPotion`, `DefensePotion`, `MagicDmgPotion`).

### 4. Game Controller & Turn Scheduler (`controller`, `turns`)

* `GameController`: manages the game loop.
* `TurnScheduler`: tracks entities, ticks their action bars, and dictates who acts next, based on weight.

### 5. Map (`map`)

A spatial grid representation composed of `Panel` objects. Entities can navigate between adjacent panels using the `Move` action.

---

## Technologies Used

* **Language:** Scala 3
* **Testing Framework:** MUnit (used for unit and smoke testing)
