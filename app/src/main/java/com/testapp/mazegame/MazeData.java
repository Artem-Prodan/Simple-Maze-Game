package com.testapp.mazegame;

public class MazeData {
    /*
     * 1  = left
     * 2  = right
     * 4  = up
     * 8  = down
     * 16 = start room marker
     *
     * when room with value 0, then finish room.
     */
    public static final int[][] MAZE = {
            {10, 8, 10, 9},
            {28, 1, 0, 12},
            {12, 10, 9, 13},
            {6, 5, 6, 5}
    };
}
