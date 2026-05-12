package com.maze;

import com.maze.core.Game;

/**
 * Entry point for the Maze of Destiny game.
 */
public class Main {
    public static void main(String[] args) {
        try {
            Game game = new Game();
            game.start();
        } catch (Exception e) {
            System.err.println("A fatal error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
