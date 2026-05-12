package com.maze.items;

/**
 * Represents a weapon item that increases player damage.
 */
public class Weapon extends Item {
    private int damageBoost;

    public Weapon(String name, String description, int damageBoost) {
        super(name, description);
        this.damageBoost = damageBoost;
    }

    public int getDamageBoost() {
        return damageBoost;
    }

    @Override
    public String toString() {
        return super.toString() + " (Damage: +" + damageBoost + ")";
    }
}
