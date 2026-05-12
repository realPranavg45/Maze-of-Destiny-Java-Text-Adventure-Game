package com.maze.core;

import com.maze.items.Item;
import com.maze.items.Weapon;
import com.maze.world.Room;

/**
 * Represents the player character.
 * Handles health, location, and movement.
 */
public class Player {
    private String name;
    private int health;
    private int maxHealth;
    private Inventory inventory;
    private Room currentRoom;
    private int baseDamage;

    public Player(String name, Room startingRoom) {
        this.name = name;
        this.maxHealth = 100;
        this.health = maxHealth;
        this.inventory = new Inventory(5);
        this.currentRoom = startingRoom;
        this.baseDamage = 10;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.min(health, maxHealth);
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) this.health = 0;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int calculateDamage() {
        int totalDamage = baseDamage;
        for (Item item : inventory.getItems()) {
            if (item instanceof Weapon) {
                totalDamage += ((Weapon) item).getDamageBoost();
            }
        }
        return totalDamage;
    }

    public void displayStats() {
        System.out.println("\n--- Player Stats ---");
        System.out.println("Name: " + name);
        System.out.println("Health: " + health + "/" + maxHealth);
        System.out.println("Attack Power: " + calculateDamage());
        System.out.println("Location: " + currentRoom.getName());
        inventory.display();
    }
}
