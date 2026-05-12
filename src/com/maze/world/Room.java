package com.maze.world;

import com.maze.items.Item;
import com.maze.entities.Enemy;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a location in the game world.
 */
public class Room {
    private String name;
    private String description;
    private Map<String, Room> exits;
    private List<Item> items;
    private boolean isWinRoom;
    private Enemy enemy;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.isWinRoom = false;
    }

    public void setExit(String direction, Room neighbor) {
        exits.put(direction.toLowerCase(), neighbor);
    }

    public Room getExit(String direction) {
        return exits.get(direction.toLowerCase());
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public Item removeItem(String itemName) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                items.remove(item);
                return item;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public String getLongDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- ").append(name).append(" ---\n");
        sb.append(description).append("\n");
        sb.append(getExitString()).append("\n");
        sb.append(getItemString());
        if (enemy != null) {
            sb.append("\n[!] DANGER: A ").append(enemy.getName()).append(" is here! (").append(enemy.getDescription()).append(")");
        }
        return sb.toString();
    }

    private String getExitString() {
        return "Exits: " + String.join(", ", exits.keySet());
    }

    private String getItemString() {
        if (items.isEmpty()) {
            return "There are no items here.";
        }
        StringBuilder sb = new StringBuilder("Items here: ");
        for (Item item : items) {
            sb.append("[").append(item.getName()).append("] ");
        }
        return sb.toString();
    }

    public boolean isWinRoom() {
        return isWinRoom;
    }

    public void setWinRoom(boolean winRoom) {
        isWinRoom = winRoom;
    }
    
    public List<Item> getItems() {
        return items;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }
}
