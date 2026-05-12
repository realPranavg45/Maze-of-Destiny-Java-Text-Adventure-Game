package com.maze.core;

import com.maze.items.Consumable;
import com.maze.items.Item;
import com.maze.world.Room;
import com.maze.entities.Enemy;

/**
 * Handles the game logic, command parsing, and interactions.
 */
public class GameLogic {
    private Player player;
    private boolean isRunning;

    public GameLogic(Player player) {
        this.player = player;
        this.isRunning = true;
    }

    public void processCommand(String input) {
        String[] parts = input.toLowerCase().split(" ", 2);
        String command = parts[0];
        String argument = parts.length > 1 ? parts[1] : "";

        switch (command) {
            case "go":
            case "move":
                handleMove(argument);
                break;
            case "take":
            case "get":
                handleTake(argument);
                break;
            case "use":
                handleUse(argument);
                break;
            case "inventory":
            case "i":
                player.getInventory().display();
                break;
            case "attack":
            case "fight":
                handleAttack();
                break;
            case "look":
            case "l":
                System.out.println(player.getCurrentRoom().getLongDescription());
                break;
            case "stats":
                player.displayStats();
                break;
            case "help":
            case "h":
                displayHelp();
                break;
            case "quit":
            case "exit":
                isRunning = false;
                System.out.println("Thanks for playing!");
                break;
            default:
                System.out.println("I don't understand that command. Type 'help' for options.");
        }
    }

    private void handleMove(String direction) {
        if (direction.isEmpty()) {
            System.out.println("Move where? (e.g., 'go north')");
            return;
        }

        Room nextRoom = player.getCurrentRoom().getExit(direction);
        if (nextRoom != null) {
            player.setCurrentRoom(nextRoom);
            System.out.println("You move to the " + direction + ".");
            System.out.println(player.getCurrentRoom().getLongDescription());
            
            if (nextRoom.getEnemy() != null) {
                System.out.println("\nYou are confronted by " + nextRoom.getEnemy().getName() + "!");
                System.out.println("Type 'attack' to fight!");
            }

            if (nextRoom.isWinRoom()) {
                System.out.println("\nCONGRATULATIONS! You have reached the end of the maze!");
                isRunning = false;
            }
        } else {
            System.out.println("You can't go that way.");
        }
    }

    private void handleTake(String itemName) {
        if (itemName.isEmpty()) {
            System.out.println("Take what?");
            return;
        }

        Item item = player.getCurrentRoom().removeItem(itemName);
        if (item != null) {
            if (player.getInventory().addItem(item)) {
                System.out.println("You picked up the " + item.getName() + ".");
            } else {
                System.out.println("Your inventory is full! Drop something first.");
                player.getCurrentRoom().addItem(item); // Put it back
            }
        } else {
            System.out.println("That item isn't here.");
        }
    }

    private void handleUse(String itemName) {
        if (itemName.isEmpty()) {
            System.out.println("Use what?");
            return;
        }

        Item item = player.getInventory().getItem(itemName);
        if (item instanceof Consumable) {
            Consumable consumable = (Consumable) item;
            player.setHealth(player.getHealth() + consumable.getHealthRestore());
            player.getInventory().removeItem(itemName);
            System.out.println("You used the " + itemName + " and restored " + consumable.getHealthRestore() + " HP.");
        } else if (item != null) {
            System.out.println("You can't use that right now.");
        } else {
            System.out.println("You don't have that item.");
        }
    }

    private void handleAttack() {
        Enemy enemy = player.getCurrentRoom().getEnemy();
        if (enemy == null) {
            System.out.println("There is nothing here to attack.");
            return;
        }

        int playerDamage = player.calculateDamage();
        enemy.takeDamage(playerDamage);
        System.out.println("You strike the " + enemy.getName() + " for " + playerDamage + " damage!");

        if (enemy.isAlive()) {
            int enemyDamage = enemy.getDamage();
            player.takeDamage(enemyDamage);
            System.out.println("The " + enemy.getName() + " counters and deals " + enemyDamage + " damage to you!");
            System.out.println("Your health: " + player.getHealth());
        } else {
            System.out.println("You have defeated the " + enemy.getName() + "!");
            player.getCurrentRoom().setEnemy(null);
        }
    }

    private void displayHelp() {
        System.out.println("\n--- Available Commands ---");
        System.out.println("go [direction]  - Move (north, south, east, west)");
        System.out.println("look            - Look around");
        System.out.println("take [item]     - Pick up an item");
        System.out.println("use [item]      - Use a potion/item");
        System.out.println("attack          - Fight an enemy in the room");
        System.out.println("inventory       - View items");
        System.out.println("stats           - View health/attack");
        System.out.println("help            - Show commands");
        System.out.println("quit            - Exit game");
    }

    public boolean isRunning() {
        return isRunning;
    }
}
