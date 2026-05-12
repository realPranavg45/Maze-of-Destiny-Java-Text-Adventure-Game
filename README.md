# Maze of Destiny - Text Adventure Game

A console-based text adventure game built in Java using Object-Oriented Programming principles.

## Features
- **Maze Navigation**: Explore different rooms with unique descriptions and exits.
- **Inventory Management**: Pick up, drop, and use items.
- **Combat & Health**: Manage your health and (optionally) encounter challenges.
- **Dynamic Interactions**: Interact with objects and make decisions to progress.
- **Win/Lose Conditions**: Reach the treasury to win or perish in the maze.

## Core OOP Principles Demonstrated
- **Inheritance**: `Weapon` and `Consumable` inherit from the `Item` base class.
- **Encapsulation**: Private fields with public getters and setters in `Player`, `Room`, etc.
- **Collections**: Use of `ArrayList` and `HashMap` for inventory and room exits.
- **Modular Design**: Separate classes for logic, world-building, and entities.
- **Exception Handling**: Try-catch blocks in the main entry point.

## Project Structure
```
MAZE/
├── src/
│   └── com/
│       └── maze/
│           ├── Main.java           # Entry point
│           ├── core/
│           │   ├── Game.java       # Main game loop and engine
│           │   ├── Player.java     # Player stats and actions
│           │   ├── Inventory.java  # Item management
│           │   └── GameLogic.java  # Command parsing
│           ├── world/
│           │   └── Room.java       # Room definitions
│           ├── items/
│           │   ├── Item.java       # Base class
│           │   ├── Weapon.java     # Subclass
│           │   └── Consumable.java # Subclass
│           └── entities/
│               └── Enemy.java      # Enemy logic
└── README.md
```

## How to Run
1. Ensure you have Java (JDK 8+) installed.
2. Open your terminal/command prompt.
3. Navigate to the project root directory.
4. Compile the project:
   ```cmd
   javac -d bin src/com/maze/*.java src/com/maze/core/*.java src/com/maze/world/*.java src/com/maze/items/*.java src/com/maze/entities/*.java
   ```
5. Run the game:
   ```cmd
   java -cp bin com.maze.Main
   ```

## Sample Gameplay Flow
1. Start at the **Maze Entrance**.
2. Type `look` to see the surroundings.
3. Type `go north` to enter the hallway.
4. Go `east` to the **Armory** and `take sword`.
5. Go `west` back to the hallway, then `north` to find the **Treasury** and win!
