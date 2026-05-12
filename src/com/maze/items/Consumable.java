package com.maze.items;

/**
 * Represents a consumable item that can restore health.
 */
public class Consumable extends Item {
    private int healthRestore;

    public Consumable(String name, String description, int healthRestore) {
        super(name, description);
        this.healthRestore = healthRestore;
    }

    public int getHealthRestore() {
        return healthRestore;
    }

    @Override
    public String toString() {
        return super.toString() + " (Heals: " + healthRestore + " HP)";
    }
}
