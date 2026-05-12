package com.maze.core;

import com.maze.items.Item;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages a collection of items.
 * Demonstrates the Collections Framework.
 */
public class Inventory {
    private List<Item> items;
    private int capacity;

    public Inventory(int capacity) {
        this.items = new ArrayList<>();
        this.capacity = capacity;
    }

    public boolean addItem(Item item) {
        if (items.size() < capacity) {
            items.add(item);
            return true;
        }
        return false;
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

    public Item getItem(String itemName) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return item;
            }
        }
        return null;
    }

    public void display() {
        if (items.isEmpty()) {
            System.out.println("Your inventory is empty.");
        } else {
            System.out.println("Inventory (" + items.size() + "/" + capacity + "):");
            for (Item item : items) {
                System.out.println("- " + item);
            }
        }
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    public List<Item> getItems() {
        return items;
    }
}
