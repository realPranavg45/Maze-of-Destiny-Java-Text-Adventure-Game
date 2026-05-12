package com.maze.core;

import com.maze.items.Consumable;
import com.maze.items.Weapon;
import com.maze.world.Room;
import com.maze.entities.Enemy;
import java.util.Scanner;

/**
 * Main Game Engine class.
 * Initializes the world and starts the game loop.
 */
public class Game {
    private Player player;
    private GameLogic logic;
    private Scanner scanner;

    public Game() {
        initializeWorld();
        this.logic = new GameLogic(player);
        this.scanner = new Scanner(System.in);
    }

    private void initializeWorld() {
        // Create Rooms
        Room entrance = new Room("Maze Entrance", "A cold, stone entrance with vines climbing the walls.");
        Room hallway = new Room("Dark Hallway", "A narrow hallway where torches flicker dimly.");
        Room armory = new Room("Ancient Armory", "Rusting shields and broken swords line the walls.");
        Room kitchen = new Room("Old Kitchen", "The smell of rotting food lingers here.");
        Room treasury = new Room("Golden Treasury", "Sparkling gold and jewels fill the room! You found the exit!");
        
        // Connect Rooms
        entrance.setExit("north", hallway);
        
        hallway.setExit("south", entrance);
        hallway.setExit("east", armory);
        hallway.setExit("west", kitchen);
        hallway.setExit("north", treasury);
        
        armory.setExit("west", hallway);
        kitchen.setExit("east", hallway);
        
        // Add Enemies
        hallway.setEnemy(new Enemy("Shadow Guard", "A spectral figure in rusted plate armor.", 40, 15));
        
        // Add Items
        armory.addItem(new Weapon("Sword", "A sharp steel blade.", 15));
        kitchen.addItem(new Consumable("Potion", "A glowing red liquid.", 20));
        entrance.addItem(new Consumable("Apple", "A slightly bruised apple.", 5));
        
        // Set Win Condition
        treasury.setWinRoom(true);
        
        // Initialize Player
        this.player = new Player("Adventurer", entrance);
    }

    public void start() {
        System.out.println("================================");
        System.out.println("   WELCOME TO THE MAZE GAME     ");
        System.out.println("================================");
        System.out.println("Type 'help' to see available commands.");
        System.out.println(player.getCurrentRoom().getLongDescription());

        while (logic.isRunning() && player.isAlive()) {
            System.out.print("\n> ");
            String input = scanner.nextLine();
            logic.processCommand(input);
            
            if (!player.isAlive()) {
                System.out.println("\nGAME OVER. You have perished in the maze.");
                break;
            }
        }
        
        System.out.println("\nThanks for playing Maze of Destiny!");
    }
}
